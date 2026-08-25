package com.co.finandina.cet.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.cet.enums.DatosProductoFF;
import com.co.finandina.cet.userinterfaces.MenuEditarProductoCet;
import com.co.finandina.cet.userinterfaces.PaginaNuevoCasoFinanFast;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;

/**
 * Abre el modal "Editar Productos" y completa todos los campos del flujo CET.
 *
 * Flujo (extraído del DOM real con Chrome Extension):
 *  1. Tipo Subproducto         → Crédito Vehículo
 *  2. Plazo (Meses)            → Excel: 60
 *  3. Origen de la Compra      → Concesionario
 *  4. ¿Es Crédito Comisión FNG?→ No
 *  5. Tipo de Solicitud        → Nueva
 *  6. Ciudad Origen de Compra  → autocomplete: BOGOTA
 *  7. Concesionario            → autocomplete: AG OMEGA
 *  8. Matriz Fasecolda         → lupa → buscar CX30 → seleccionar fila
 *  9. Año Modelo Vehículo      → Excel: 2027
 * 10. Uso del Vehículo         → Particular
 * 11. Estado del Vehículo      → Nuevo
 * 12. ¿Es Vehículo de Carga?   → No
 * 13. Línea Verde              → según Excel (Vehículo eléctrico)
 * 14. Calcular Monto Comercial
 * 15. Guardar
 */
public class EditarProductoCet implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    WebDriver driver = ThucydidesWebDriverSupport.getDriver();
    String plazo      = DatosProductoFF.PLAZO.valor().trim();
    String facecolda  = DatosProductoFF.FACECOLDA.valor().trim();
    String modelo     = DatosProductoFF.MODELO.valor().trim();
    String lineaVerde = DatosProductoFF.LINEA_VERDE.valor().trim();

    // ── Abrir modal Editar Producto ───────────────────────────────────────────
    abrirEditorProducto(actor);

    // ── 1. Tipo Subproducto → Crédito Vehículo ──────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.SELECTOR_TIPO_SUBPRODUCTO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProductoCet.SELECTOR_TIPO_SUBPRODUCTO)
    );
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.OPCION_CREDITO_VEHICULO_SUB, isVisible())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.OPCION_CREDITO_VEHICULO_SUB)
    );
    Espera.unSegundo();

    // ── 2. Plazo (Meses) — Solo si NO es vehículo eléctrico ─────────────────
    boolean esElectrico = lineaVerde.toLowerCase().replace("é","e").contains("electrico")
        || lineaVerde.toLowerCase().contains("electr");
    // Plazo siempre requerido — usar JS para setear valor y disparar eventos Bizagi
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.TXT_PLAZO, isVisible())
            .forNoMoreThan(15).seconds()
    );
    String plazoValor = plazo.isEmpty() ? "60" : plazo; // Siempre usar valor del Excel
    WebElement plazoEl = MenuEditarProductoCet.TXT_PLAZO.resolveFor(actor);
    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].value = arguments[1];" +
        "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
        "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));" +
        "arguments[0].dispatchEvent(new Event('blur', {bubbles:true}));",
        plazoEl, plazoValor);
    Espera.unSegundo();

    // ── 3. Origen de la Compra → Concesionario ───────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.SELECTOR_ORIGEN_COMPRA, isClickable())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.SELECTOR_ORIGEN_COMPRA)
    );
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.OPCION_CONCESIONARIO, isVisible())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.OPCION_CONCESIONARIO)
    );
    Espera.unSegundo();

    // ── 4. ¿Es Crédito Comisión del FNG? → No ────────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.RADIO_NO_CREDITO_FNG, isClickable())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.RADIO_NO_CREDITO_FNG)
    );

    // ── 5. Tipo de Solicitud → Nueva ─────────────────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.RADIO_NUEVA_SOLICITUD, isClickable())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.RADIO_NUEVA_SOLICITUD)
    );
    Espera.unSegundo();

    // ── 6. Ciudad Origen de Compra → BOGOTA ─────────────────────────────────
    seleccionarAutocomplete(actor, driver,
        MenuEditarProductoCet.TXT_CIUDAD_ORIGEN_COMPRA,
        MenuEditarProductoCet.OPCION_AUTOCOMPLETE_CIUDAD, "BOGOTA");

    // ── 7. Concesionario → AG OMEGA ─────────────────────────────────────────
    seleccionarAutocomplete(actor, driver,
        MenuEditarProductoCet.TXT_CONCESIONARIO,
        MenuEditarProductoCet.OPCION_AUTOCOMPLETE_CONCESIONARIO, "AG OMEGA");

    // ── 8. Matriz Fasecolda → lupa → buscar → fila ──────────────────────────
    buscarFasecolda(actor, facecolda);

    // ── 9. Año Modelo Vehículo ────────────────────────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.TXT_ANIO_MODELO, isClickable())
            .forNoMoreThan(15).seconds()
    );
    MenuEditarProductoCet.TXT_ANIO_MODELO.resolveFor(actor).clear();
    actor.attemptsTo(Enter.theValue(modelo).into(MenuEditarProductoCet.TXT_ANIO_MODELO));
    actor.attemptsTo(Enter.keyValues(Keys.TAB).into(MenuEditarProductoCet.TXT_ANIO_MODELO));

    // ── 10. Uso del Vehículo → Particular ────────────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.SELECTOR_USO_VEHICULO, isClickable())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.SELECTOR_USO_VEHICULO)
    );
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.OPCION_PARTICULAR_USO, isVisible())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.OPCION_PARTICULAR_USO)
    );
    Espera.unSegundo();

    // ── 11. Estado del Vehículo → Nuevo ──────────────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.SELECTOR_ESTADO_VEHICULO, isClickable())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.SELECTOR_ESTADO_VEHICULO)
    );
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.OPCION_NUEVO_ESTADO, isVisible())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.OPCION_NUEVO_ESTADO)
    );
    Espera.unSegundo();

    // ── 12. ¿Es Vehículo de Carga? → No ──────────────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.RADIO_NO_VEHICULO_CARGA, isClickable())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.RADIO_NO_VEHICULO_CARGA)
    );
    Espera.unSegundo();

    // ── 13. Línea Verde → según Excel ────────────────────────────────────────
    seleccionarLineaVerde(actor, lineaVerde);

    // ── 15. Calcular Monto Comercial de la Garantía (ANTES del Plan) ──────────
    WebElement btnCalc = MenuEditarProductoCet.BTN_CALCULAR_GARANTIA.resolveFor(actor);
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});arguments[0].click();", btnCalc);
    Espera.tresSegundos();

    // ── 14. Tipo Plan de Vehículo → Tradicional (DESPUÉS del Calcular) ──────
    // Calcular activa el Plan en el DOM. Forzar display:block y seleccionar.
    final String PLAN_INPUT_ID   = "combo-76f0e0c2-8f7d-4e90-8c11-5b4c50e5f3a1";
    final String PLAN_LISTBOX_ID = "listbox-76f0e0c2-8f7d-4e90-8c11-5b4c50e5f3a1";
    ((JavascriptExecutor) driver).executeScript(
        "var inp = document.getElementById(arguments[0]);" +
        "if (!inp) return;" +
        "var el = inp;" +
        "while(el) {" +
        "  if(el.style && el.style.display === 'none') { el.style.display = 'block'; }" +
        "  el = el.parentElement;" +
        "}",
        PLAN_INPUT_ID);
    Espera.unSegundo();
    for (int intento = 0; intento < 3; intento++) {
      ((JavascriptExecutor) driver).executeScript(
          "var inp = document.getElementById(arguments[0]);" +
          "if (!inp) return;" +
          "inp.scrollIntoView({block:'center'});" +
          "var btn = inp.closest('.ui-selectmenu').querySelector('.ui-selectmenu-btn');" +
          "if (btn) btn.click();",
          PLAN_INPUT_ID);
      Espera.dosSegundos();
      ((JavascriptExecutor) driver).executeScript(
          "var opt = document.querySelector('#' + arguments[0] + ' #opt-1');" +
          "if (opt) opt.click();",
          PLAN_LISTBOX_ID);
      Espera.unSegundo();
      String planVal = (String) ((JavascriptExecutor) driver).executeScript(
          "var inp = document.getElementById(arguments[0]); return inp ? inp.value : '';",
          PLAN_INPUT_ID);
      if (planVal != null && planVal.toLowerCase().contains("tradicional")) break;
    }

    // ── 16. Guardar y esperar que cierre el overlay ───────────────────────────
    WebElement btnGuardar = MenuEditarProductoCet.BTN_GUARDAR.resolveFor(actor);
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});arguments[0].click();", btnGuardar);
    // Esperar a que desaparezca el overlay ui-widget-overlay antes de continuar
    Espera.tresSegundos();
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.RADIOBUTTON_APROBAR_DECISION, isVisible())
            .forNoMoreThan(30).seconds()
    );
  }

  private <T extends Actor> void abrirEditorProducto(T actor) {
    // Paso 1: clic en tbody para seleccionar la fila y mostrar el menú de acciones
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.BTN_EDITAR_PRODUCTO_CET, isVisible())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaNuevoCasoFinanFast.BTN_EDITAR_PRODUCTO_CET)
    );
    Espera.unSegundo();

    // Paso 2: el lápiz está cubierto por div.ui-bizagi-buttons-group → usar JS click
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.ICONO_LAPIZ_PRODUCTO, isVisible())
            .forNoMoreThan(15).seconds()
    );
    WebElement lapiz = PaginaNuevoCasoFinanFast.ICONO_LAPIZ_PRODUCTO.resolveFor(actor);
    WebDriver driver = ThucydidesWebDriverSupport.getDriver();
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", lapiz);
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", lapiz);

    // Esperar apertura del modal y MAXIMIZAR para ver todos los campos
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.SELECTOR_TIPO_SUBPRODUCTO, isVisible())
            .forNoMoreThan(30).seconds()
    );
    // Clic en el botón maximizar — clase exacta: ui-dialog-titlebar-maximize
    ((JavascriptExecutor) driver).executeScript(
        "var btn = document.querySelector('.ui-dialog-titlebar-maximize');" +
        "if(btn) btn.click();");
    Espera.unSegundo();
  }

  private <T extends Actor> void buscarFasecolda(T actor, String referencia) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.BTN_LUPA_FASECOLDA, isClickable())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.BTN_LUPA_FASECOLDA)
    );
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.TXT_REFERENCIA_FASECOLDA, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarProductoCet.TXT_REFERENCIA_FASECOLDA.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(referencia).into(MenuEditarProductoCet.TXT_REFERENCIA_FASECOLDA),
        Click.on(MenuEditarProductoCet.BTN_BUSCAR_FASECOLDA)
    );
    Espera.tresSegundos();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.FILA_RESULTADO_FASECOLDA, isVisible())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.FILA_RESULTADO_FASECOLDA)
    );
    Espera.dosSegundos();
  }

  private <T extends Actor> void seleccionarLineaVerde(T actor, String lineaVerde) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProductoCet.SELECTOR_LINEA_VERDE, isClickable())
            .forNoMoreThan(15).seconds(),
        Click.on(MenuEditarProductoCet.SELECTOR_LINEA_VERDE)
    );
    String norm = lineaVerde.toLowerCase()
        .replace("é","e").replace("á","a").replace("í","i").replace("ó","o").trim();
    Target opcion;
    if (norm.contains("electrico") || norm.contains("electr")) {
      opcion = MenuEditarProductoCet.OPCION_VEHICULO_ELECTRICO_LINEA;
    } else if (norm.contains("hibrido") || norm.contains("hibrido")) {
      opcion = MenuEditarProductoCet.OPCION_VEHICULO_HIBRIDO_LINEA;
    } else if (norm.contains("diesel")) {
      opcion = MenuEditarProductoCet.OPCION_DIESEL_LINEA;
    } else if (norm.contains("gas") && !norm.contains("gasolina")) {
      opcion = MenuEditarProductoCet.OPCION_GAS_LINEA;
    } else {
      opcion = MenuEditarProductoCet.OPCION_GASOLINA_LINEA;
    }
    actor.attemptsTo(
        WaitUntil.the(opcion, isVisible()).forNoMoreThan(15).seconds(),
        Click.on(opcion)
    );
    Espera.unSegundo();
  }

  /**
   * Escribe en autocomplete y selecciona el primer li con JS click.
   */
  private <T extends Actor> void seleccionarAutocomplete(T actor, WebDriver driver,
      net.serenitybdd.screenplay.targets.Target txtTarget,
      net.serenitybdd.screenplay.targets.Target optTarget,
      String texto) {
    WebElement inp = txtTarget.resolveFor(actor);
    ((JavascriptExecutor) driver).executeScript("arguments[0].value='';", inp);
    actor.attemptsTo(Click.on(txtTarget));
    actor.attemptsTo(Enter.theValue(texto).into(txtTarget));
    Espera.dosSegundos();
    try {
      WebElement opt = optTarget.resolveFor(actor);
      ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);arguments[0].click();", opt);
    } catch (Exception e) {
      actor.attemptsTo(Enter.keyValues(org.openqa.selenium.Keys.DOWN).into(txtTarget));
      actor.attemptsTo(Enter.keyValues(org.openqa.selenium.Keys.ENTER).into(txtTarget));
    }
    Espera.unSegundo();
  }

  public static EditarProductoCet enPagina() {
    return Tasks.instrumented(EditarProductoCet.class);
  }
}
