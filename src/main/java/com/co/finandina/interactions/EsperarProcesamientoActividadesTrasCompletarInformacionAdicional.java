package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class EsperarProcesamientoActividadesTrasCompletarInformacionAdicional implements Task {

  private final boolean requiereConfirmacion;

  public EsperarProcesamientoActividadesTrasCompletarInformacionAdicional(boolean requiereConfirmacion) {
    this.requiereConfirmacion = requiereConfirmacion;
  }

  @Override
  public <T extends Actor> void performAs(T actor) {
    // Dar click a boton siguiente
    actor.attemptsTo(
        Click.on(PaginaCompletarInformacionSolicitud.BTN_SIGUIENTE)
    );

    // Esperar aparezca boton aceptar y darle click solo si el flujo lo requiere
    if (requiereConfirmacion) {
      actor.attemptsTo(
          WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_ACEPTAR, isVisible())
              .forNoMoreThan(30).seconds(),
          Click.on(PaginaCompletarInformacionSolicitud.BTN_ACEPTAR)
      );
    }else {
      actor.attemptsTo(
          WaitUntil.the(PaginaCompletarInformacionSolicitud.LOODER_FINALIZAR, isVisible())
              .forNoMoreThan(30).seconds(),
          WaitUntil.the(PaginaCompletarInformacionSolicitud.LOODER_FINALIZAR, isNotVisible())
              .forNoMoreThan(300).seconds()
      );
    }

    // Esperar aparezca el encabezado de informacion basica
    Espera.tresSegundos(); // Reducido de 10s a 3s
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.ENCABEZADO_INFORMACION_BASICA, isVisible())
            .forNoMoreThan(300).seconds()
    );
  }

  public static EsperarProcesamientoActividadesTrasCompletarInformacionAdicional conConfirmacion() {
    return Tasks.instrumented(
        EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.class,
        true
    );
  }

  public static EsperarProcesamientoActividadesTrasCompletarInformacionAdicional sinConfirmacion() {
    return Tasks.instrumented(
        EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.class,
        false
    );
  }
}