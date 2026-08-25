package com.co.finandina.cet.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.cet.userinterfaces.PaginaNuevoCasoFinanFast;
import com.co.finandina.userinterfaces.PaginaPrincipal;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

/**
 * Navega desde la pantalla principal hasta la primera pantalla del proceso CET:
 * Nuevo Caso → FinanFast → Vehículo CET → Solicitud Crédito de Vehículo CET
 *
 * DOM confirmado:
 *   FinanFast  → //li[contains(@class,'category')][.//h3[normalize-space()='FinanFast']]
 *   Vehículo CET → //*[@id='allProcesses']/ul[2]/li  (biz-autotest="newcase__category__4")
 *   Solicitud CET → //li[contains(@class,'process')]//span[contains(.,'Solicitud') and contains(.,'CET')]
 */
public class CrearNuevaSolicitudCet implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    // Abrir menú Nuevo Caso
    actor.attemptsTo(Click.on(PaginaPrincipal.MENU_NUEVO_CASO));
    Espera.unSegundo();

    // Verificar si el acceso rápido ya muestra la opción CET en procesos recientes
    boolean accesoRapidoCet = PaginaNuevoCasoFinanFast.MENU_SOLICITUD_CREDITO_VEHICULO_CET
        .resolveFor(actor).isVisible();

    if (accesoRapidoCet) {
      actor.attemptsTo(Click.on(PaginaNuevoCasoFinanFast.MENU_SOLICITUD_CREDITO_VEHICULO_CET));
    } else {
      // ── Paso 1: clic en FinanFast ──────────────────────────────────────────
      actor.attemptsTo(
          WaitUntil.the(PaginaNuevoCasoFinanFast.MENU_FINANFAST, isVisible())
              .forNoMoreThan(15).seconds(),
          Click.on(PaginaNuevoCasoFinanFast.MENU_FINANFAST)
      );
      Espera.unSegundo();

      // ── Paso 2: clic en Vehículo CET ──────────────────────────────────────
      // XPath primario: //*[@id='allProcesses']/ul[2]/li  (el li.category con h3='Vehiculo CET')
      actor.attemptsTo(
          WaitUntil.the(PaginaNuevoCasoFinanFast.MENU_VEHICULO_CET, isVisible())
              .forNoMoreThan(15).seconds(),
          Click.on(PaginaNuevoCasoFinanFast.MENU_VEHICULO_CET)
      );
      Espera.unSegundo();

      // ── Paso 3: clic en Solicitud Crédito de Vehículo CET ─────────────────
      actor.attemptsTo(
          WaitUntil.the(PaginaNuevoCasoFinanFast.MENU_SOLICITUD_CREDITO_VEHICULO_CET, isVisible())
              .forNoMoreThan(15).seconds(),
          Click.on(PaginaNuevoCasoFinanFast.MENU_SOLICITUD_CREDITO_VEHICULO_CET)
      );
    }

    // Esperar que cargue la primera pantalla del proceso CET
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoFinanFast.RADIOBUTTON_NO_CODIGO_ALIADO, isVisible())
            .forNoMoreThan(60).seconds()
    );
  }

  public static CrearNuevaSolicitudCet enPagina() {
    return Tasks.instrumented(CrearNuevaSolicitudCet.class);
  }
}
