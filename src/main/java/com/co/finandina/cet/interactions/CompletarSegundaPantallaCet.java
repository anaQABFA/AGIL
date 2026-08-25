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

/**
 * Completa la segunda pantalla del proceso CET (tab "Solicitudes en Curso"):
 * 1. Clic en "Consultar historial de casos"
 * 2. ¿Desea Continuar con la Solicitud Actual? → Sí
 * 3. Decisión Registrar Solicitud               → Aprobar
 * 4. Clic en Siguiente
 */
public class CompletarSegundaPantallaCet implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {

    // ── 1. Clic en "Consultar historial de casos" ─────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.BTN_CONSULTAR_HISTORIAL, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaNuevoCasoFinanFast.BTN_CONSULTAR_HISTORIAL)
    );
    Espera.tresSegundos();

    // ── 2. ¿Desea Continuar con la Solicitud Actual? → Sí ────────────────────
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.RADIOBUTTON_SI_CONTINUAR_SOLICITUD, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaNuevoCasoFinanFast.RADIOBUTTON_SI_CONTINUAR_SOLICITUD)
    );
    Espera.unSegundo();

    // ── 3. Decisión Registrar Solicitud → Aprobar ─────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.RADIOBUTTON_APROBAR_DECISION, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaNuevoCasoFinanFast.RADIOBUTTON_APROBAR_DECISION)
    );
    Espera.unSegundo();

    // ── 4. Siguiente ──────────────────────────────────────────────────────────
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.BTN_SIGUIENTE, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaNuevoCasoFinanFast.BTN_SIGUIENTE)
    );
  }

  public static CompletarSegundaPantallaCet enPagina() {
    return Tasks.instrumented(CompletarSegundaPantallaCet.class);
  }
}
