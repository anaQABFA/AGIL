package com.co.finandina.cet.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.cet.userinterfaces.PaginaNuevoCasoFinanFast;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Completa la primera pantalla del proceso CET (tab "Información Solicitud"):
 * 1. ¿Tienes Código Aliado Referido? → No
 * 2. Fuente del negocio             → Mercado Natural  (opt-12)
 * 3. Origen del negocio             → Llamada          (opt-1609)
 * 4. Editar Producto con datos DatosFF.xlsx
 * 5. Decisión Registrar Solicitud   → Aprobar
 *
 * NOTA: El flujo CET NO tiene sección de Participantes en esta pantalla.
 */
public class CompletarPrimeraPantallaCet implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    WebDriver driver = ThucydidesWebDriverSupport.getDriver();

    // ── 1. ¿Tienes Código Aliado Referido? → No ───────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.RADIOBUTTON_NO_CODIGO_ALIADO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaNuevoCasoFinanFast.RADIOBUTTON_NO_CODIGO_ALIADO)
    );
    Espera.unSegundo();

    // ── 2. Fuente del negocio → Mercado Natural ───────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.SELECTOR_FUENTE_NEGOCIO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaNuevoCasoFinanFast.SELECTOR_FUENTE_NEGOCIO)
    );
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.OPCION_MERCADO_NATURAL_FUENTE, isVisible())
            .forNoMoreThan(15).seconds()
    );
    // JS click para evitar intercepción del overlay de Bizagi
    WebElement optFuente = PaginaNuevoCasoFinanFast.OPCION_MERCADO_NATURAL_FUENTE.resolveFor(actor);
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", optFuente);
    Espera.unSegundo();

    // ── 3. Origen del negocio → Llamada ──────────────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.SELECTOR_ORIGEN_NEGOCIO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaNuevoCasoFinanFast.SELECTOR_ORIGEN_NEGOCIO)
    );
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.OPCION_LLAMADA_ORIGEN, isVisible())
            .forNoMoreThan(15).seconds()
    );
    WebElement optOrigen = PaginaNuevoCasoFinanFast.OPCION_LLAMADA_ORIGEN.resolveFor(actor);
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", optOrigen);
    Espera.unSegundo();

    // ── 4. Editar Producto ────────────────────────────────────────────────────
    actor.attemptsTo(EditarProductoCet.enPagina());

    // Esperar que la sección Participantes se renderice tras cerrar el modal
    Espera.tresSegundos();

    // ── 5. Adicionar Participante (aparece después de guardar el producto) ────
    actor.attemptsTo(EditarParticipanteCet.enPagina());

    // ── 6. Decisión Registrar Solicitud → Aprobar ─────────────────────────────
    // El overlay ui-widget-overlay puede estar presente si el modal de Editar Producto
    // tardó en cerrarse → esperar a que desaparezca antes de clickear
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.RADIOBUTTON_APROBAR_DECISION, isVisible())
            .forNoMoreThan(30).seconds()
    );
    Espera.dosSegundos(); // dar tiempo al overlay para desaparecer
    WebElement radioAprobar = PaginaNuevoCasoFinanFast.RADIOBUTTON_APROBAR_DECISION.resolveFor(actor);
    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView({block:'center'});arguments[0].click();", radioAprobar);
  }

  public static CompletarPrimeraPantallaCet enPagina() {
    return Tasks.instrumented(CompletarPrimeraPantallaCet.class);
  }
}
