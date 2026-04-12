package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosProducto;
import com.co.finandina.exceptions.SolicitanteNoDisponibleException;
import com.co.finandina.userinterfaces.MenuAgregarProducto;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.userinterfaces.PaginaNuevoCasoSolicitudCredito;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class EsperarProcesamientoActividadesTrasCompletarInformacionAdicional implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    //Dar click a boton siguiente
    actor.attemptsTo(
        Click.on(PaginaCompletarInformacionSolicitud.BTN_SIGUIENTE)
    );
    //Esperar aparesca boton aceptar y darle click
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_ACEPTAR, isVisible())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaCompletarInformacionSolicitud.BTN_ACEPTAR)
    );
    //Esperar aparesca el encabezado de informacion basica
    Espera.diezSegundos();
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.ENCABEZADO_INFORMACION_BASICA, isVisible())
            .forNoMoreThan(300).seconds()
    );


  }


  public static EsperarProcesamientoActividadesTrasCompletarInformacionAdicional enPagina() {
    return Tasks.instrumented(EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.class);
  }
}
