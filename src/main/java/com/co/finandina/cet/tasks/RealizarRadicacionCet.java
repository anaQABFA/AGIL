package com.co.finandina.cet.tasks;

import com.co.finandina.cet.interactions.CompletarPrimeraPantallaCet;
import com.co.finandina.cet.interactions.CompletarSegundaPantallaCet;
import com.co.finandina.cet.interactions.CrearNuevaSolicitudCet;
import com.co.finandina.cet.userinterfaces.PaginaNuevoCasoFinanFast;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

/**
 * Task principal del flujo de Radicación CET (FinanFast - Vehículo CET).
 *
 * Flujo completo:
 * 1. Navegar a Nuevo Caso → FinanFast → Vehículo CET → Solicitud Crédito de Vehículo CET
 * 2. Completar primera pantalla (tab Información Solicitud):
 *    - ¿Tienes Código Aliado Referido? → No
 *    - Fuente del negocio → Mercado Natural
 *    - Origen del negocio → Llamada
 *    - Editar Producto con datos de DatosFF.xlsx
 *    - Editar Participante con datos de DatosFF.xlsx
 *    - Decisión Registrar Solicitud → Aprobar
 * 3. Clic en Siguiente (primera pantalla)
 * 4. Completar segunda pantalla (tab Solicitudes en Curso):
 *    - Consultar historial de casos
 *    - ¿Desea Continuar con la Solicitud Actual? → Sí
 *    - Decisión Registrar Solicitud → Aprobar
 *    - Siguiente
 */
public class RealizarRadicacionCet implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {

    // ── 1. Navegar al proceso CET ─────────────────────────────────────────────
    actor.attemptsTo(CrearNuevaSolicitudCet.enPagina());

    // ── 2. Completar primera pantalla ─────────────────────────────────────────
    actor.attemptsTo(CompletarPrimeraPantallaCet.enPagina());

    // ── 3. Siguiente (primera pantalla → segunda pantalla) ────────────────────
    // Usar JS click para evitar intercepción por overlay ui-widget-overlay
    // que puede quedar tras cerrar el modal Editar Participantes
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.BTN_SIGUIENTE, isClickable())
            .forNoMoreThan(30).seconds()
    );
    Espera.dosSegundos(); // dar tiempo al overlay para desaparecer
    ((org.openqa.selenium.JavascriptExecutor)
        net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver())
        .executeScript("arguments[0].click();",
            PaginaNuevoCasoFinanFast.BTN_SIGUIENTE.resolveFor(actor));
    Espera.tresSegundos();

    // ── 4. Completar segunda pantalla ─────────────────────────────────────────
    actor.attemptsTo(CompletarSegundaPantallaCet.enPagina());
  }

  public static RealizarRadicacionCet enPagina() {
    return Tasks.instrumented(RealizarRadicacionCet.class);
  }
}
