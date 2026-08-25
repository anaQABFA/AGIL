package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.VariablesDeSesion;
import com.co.finandina.userinterfaces.PaginaAdminCasos;
import com.co.finandina.userinterfaces.PaginaPrincipal;
import com.co.finandina.utils.Espera;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class ReasignarYAbrirAnalizarSolicitud implements Task {

  private static final int MAX_PAGINAS   = 10;
  private static final String USUARIO_QA = "qs_qa";

  @Override
  public <T extends Actor> void performAs(T actor) {
    String numeroSolicitud = Serenity.sessionVariableCalled(
        VariablesDeSesion.NUMERO_SOLICITUD.getTexto());
    if (numeroSolicitud == null || numeroSolicitud.isBlank()) {
      throw new IllegalStateException(
          "No se encontró en sesión el número de solicitud para reasignar.");
    }

    abrirMenuAdminCasos(actor);
    buscarCasoPorNumero(actor, numeroSolicitud);
    reasignarActividadAnalizarSolicitud(actor);
    cerrarModalCasos(actor);
    buscarYAbrirAnalizarSolicitudEnBandeja(actor, numeroSolicitud);
  }

  // ── Paso 1: Admin → Administración de procesos → Casos ───────────────────────
  private <T extends Actor> void abrirMenuAdminCasos(T actor) {
    WebDriver driver = BrowseTheWeb.as(actor).getDriver();
    Actions actions = new Actions(driver);

    actor.attemptsTo(
        WaitUntil.the(PaginaPrincipal.LOGO_FINANDINA, isVisible())
            .forNoMoreThan(30).seconds()
    );
    Espera.esperar(2);

    // Clic 1: #menuListAdmin
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.MENU_ADMIN_BTN, isVisible())
            .forNoMoreThan(15).seconds()
    );
    Espera.clickConReintento(actor, PaginaAdminCasos.MENU_ADMIN_BTN);
    Espera.esperar(1);

    // Clic 2: #categories > ul[1]  ("Administración de procesos")
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.OPCION_ADMINISTRACION_PROCESOS, isVisible())
            .forNoMoreThan(15).seconds()
    );
    // Hover primero para revelar el submenú, luego click
    WebElement adminProcesos = PaginaAdminCasos.OPCION_ADMINISTRACION_PROCESOS.resolveFor(actor);
    actions.moveToElement(adminProcesos).perform();
    Espera.esperar(1);
    Espera.clickConReintento(actor, PaginaAdminCasos.OPCION_ADMINISTRACION_PROCESOS);
    Espera.esperar(1);

    // Clic 3: #categories > ul[3]  ("Casos")
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.OPCION_CASOS, isVisible())
            .forNoMoreThan(15).seconds()
    );
    Espera.clickConReintento(actor, PaginaAdminCasos.OPCION_CASOS);

    // Esperar que el modal de Casos cargue
    Espera.esperar(5);
  }

  // ── Paso 2: Llenar #caseInput y buscar ──────────────────────────────────────
  private <T extends Actor> void buscarCasoPorNumero(T actor, String numeroSolicitud) {
    // ID confirmado en DOM real: #caseInput (estable y semántico)
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.TXT_NUMERO_CASO, isVisible())
            .forNoMoreThan(20).seconds(),
        Enter.theValue(numeroSolicitud).into(PaginaAdminCasos.TXT_NUMERO_CASO)
    );

    // Clic en Buscar (#btn-admin-case-search confirmado)
    Espera.clickConReintento(actor, PaginaAdminCasos.BTN_BUSCAR_CASO);
    Espera.tresSegundos();
  }


  // ── Paso 3: Checkbox Analizar Solicitud → Reasignar → qs_qa ─────────────────
  private <T extends Actor> void reasignarActividadAnalizarSolicitud(T actor) {
    WebDriver driver = BrowseTheWeb.as(actor).getDriver();

    // Esperar que la tabla de resultados cargue — usar #dinamicContent confirmado
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.CHECKBOX_FILA_ANALIZAR_SOLICITUD, isVisible())
            .forNoMoreThan(30).seconds()
    );

    // Buscar la fila que tenga "Analizar Solicitud" en td[4] y marcar DOS checkboxes:
    //   CLICK 1: td[1]/input          → checkbox del caso (columna 1)
    //   CLICK 2: td[4]/ul/li[1]/input → checkbox de la ACTIVIDAD (columna 4)
    //            ↑ Este es el que habilita el botón Reasignar en Bizagi
    boolean checkboxMarcado = false;
    List<WebElement> filas = driver.findElements(
        By.xpath("//*[@id='dinamicContent']/table/tbody/tr")
    );
    for (WebElement fila : filas) {
      try {
        List<WebElement> celdaActividad = fila.findElements(By.xpath("td[4]"));
        if (!celdaActividad.isEmpty()
            && celdaActividad.get(0).getText().contains("Analizar Solicitud")) {

          // CLICK 1: checkbox columna 1 — td[1]/input
          List<WebElement> cbColumna1 = fila.findElements(
              By.xpath("td[1]/input[@type='checkbox']"));
          if (!cbColumna1.isEmpty() && cbColumna1.get(0).isDisplayed()) {
            cbColumna1.get(0).click();
          }

          Espera.unSegundo();

          // CLICK 2: checkbox actividad — td[4]/ul/li[1]/input (activa Reasignar)
          List<WebElement> cbActividad = fila.findElements(
              By.xpath("td[4]/ul/li[1]/input[@type='checkbox']"));
          if (!cbActividad.isEmpty()) {
            cbActividad.get(0).click();
            checkboxMarcado = true;
            break;
          }
        }
      } catch (Exception ignored) {}
    }

    if (!checkboxMarcado) {
      throw new IllegalStateException(
          "No se encontró la fila con 'Analizar Solicitud' en la tabla #dinamicContent. "
          + "Verifique que el caso esté en estado 'Fábrica de Crédito'.");
    }

    // Pausa para que Bizagi habilite el botón Reasignar tras marcar el checkbox
    Espera.tresSegundos();

    // Scroll y clic en Reasignar (#btn-admin-case-reassign — ID estable)
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.BTN_REASIGNAR, isVisible())
            .forNoMoreThan(15).seconds(),
        Scroll.to(PaginaAdminCasos.BTN_REASIGNAR)
    );
    Espera.clickConReintento(actor, PaginaAdminCasos.BTN_REASIGNAR);

    // Esperar que cargue el formulario "Buscar Usuario" (#userNameReassignInput)
    Espera.tresSegundos();

    // Campo confirmado en DOM real: #userNameReassignInput
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.TXT_NOMBRE_USUARIO, isVisible())
            .forNoMoreThan(20).seconds(),
        Enter.theValue(USUARIO_QA).into(PaginaAdminCasos.TXT_NOMBRE_USUARIO)
    );

    Espera.clickConReintento(actor, PaginaAdminCasos.BTN_BUSCAR_USUARIO);
    Espera.tresSegundos();

    // Clic en "Reasignar" — buscar por texto, no por ID (el ID cambia por sesión)
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.LINK_REASIGNAR_RESULTADO_USUARIO, isVisible())
            .forNoMoreThan(20).seconds()
    );
    Espera.clickConReintento(actor, PaginaAdminCasos.LINK_REASIGNAR_RESULTADO_USUARIO);
    Espera.tresSegundos();
  }

  // ── Paso 4: Cerrar modal (sin Terminar — directo al span de cierre) ───────────
  private <T extends Actor> void cerrarModalCasos(T actor) {
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.BTN_CERRAR_MODAL, isVisible())
            .forNoMoreThan(15).seconds()
    );
    Espera.clickConReintento(actor, PaginaAdminCasos.BTN_CERRAR_MODAL);
    Espera.tresSegundos();
  }

  // ── Paso 5: Buscar caso y abrir Analizar Solicitud paginando ─────────────────
  private <T extends Actor> void buscarYAbrirAnalizarSolicitudEnBandeja(T actor, String numeroSolicitud) {
    WebDriver driver = BrowseTheWeb.as(actor).getDriver();

    // Ingresar el número de caso en el buscador de la barra superior
    actor.attemptsTo(
        WaitUntil.the(PaginaAdminCasos.TXT_BUSCAR_CASO_BANDEJA, isVisible())
            .forNoMoreThan(15).seconds(),
        Enter.theValue(numeroSolicitud).into(PaginaAdminCasos.TXT_BUSCAR_CASO_BANDEJA),
        Enter.keyValues(Keys.ENTER).into(PaginaAdminCasos.TXT_BUSCAR_CASO_BANDEJA)
    );
    Espera.tresSegundos();

    // Iterar sobre las páginas usando la paginación real de Bizagi:
    // <ul><li class="bz-page active" data-page="1">...<li class="bz-page" data-page="2">...
    int paginaActual = 1;
    while (paginaActual <= MAX_PAGINAS) {

      // Buscar "Analizar Solicitud" en la página actual — leer td[4] de cada fila
      List<WebElement> filas = driver.findElements(
          By.xpath("//*[@id='ui-bizagi-wp-app-inbox-grid-cases']/tbody/tr")
      );

      for (WebElement fila : filas) {
        try {
          List<WebElement> celda = fila.findElements(By.xpath("td[4]"));
          if (!celda.isEmpty() && celda.get(0).getText().contains("Analizar Solicitud")) {
            // Clic en el span/a con el texto de la actividad dentro de td[4]
            List<WebElement> links = celda.get(0).findElements(
                By.xpath(".//*[self::a or self::span][contains(normalize-space(),'Analizar Solicitud')]")
            );
            if (!links.isEmpty()) {
              links.get(0).click();
            } else {
              celda.get(0).click();
            }
            Espera.tresSegundos();
            return; // ← encontrado y abierto
          }
        } catch (Exception ignored) {}
      }

      // No encontrado en esta página — buscar la siguiente en la paginación
      // Selector: li.bz-page[data-page="N+1"] (siguiente página disponible)
      int siguientePagina = paginaActual + 1;
      List<WebElement> btnSiguiente = driver.findElements(
          By.xpath("//li[contains(@class,'bz-page')][@data-page='" + siguientePagina + "']")
      );

      if (btnSiguiente.isEmpty()) {
        // No hay más páginas
        break;
      }

      try {
        btnSiguiente.get(0).click();
        Espera.tresSegundos();
        paginaActual = siguientePagina;
      } catch (Exception e) {
        break;
      }
    }

    throw new IllegalStateException(
        "No se encontró 'Analizar Solicitud' para el caso " + numeroSolicitud
            + " en " + paginaActual + " página(s). "
            + "Verifique que la reasignación se completó correctamente.");
  }

  public static ReasignarYAbrirAnalizarSolicitud enPagina() {
    return Tasks.instrumented(ReasignarYAbrirAnalizarSolicitud.class);
  }
}
