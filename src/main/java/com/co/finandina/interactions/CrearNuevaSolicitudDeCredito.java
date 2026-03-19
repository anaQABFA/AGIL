package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.userinterfaces.PaginaNuevoCasoSolicitudCredito;
import com.co.finandina.userinterfaces.PaginaPrincipal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class CrearNuevaSolicitudDeCredito implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    //Abrir menu nuevo caso.
    actor.attemptsTo(
        Click.on(PaginaPrincipal.MENU_NUEVO_CASO)
    );

    //Validar si aparece la opcion de credito en procesos recientes.
    boolean accesoRapidoVisible = PaginaPrincipal.MENU_NUEVO_CASO_SOLICITUD_CREDITO
        .resolveFor(actor)
        .isVisible();
    if (accesoRapidoVisible) {
      actor.attemptsTo(
          //Click acceso rapido a nuevo credito
          Click.on(PaginaPrincipal.MENU_NUEVO_CASO_SOLICITUD_CREDITO)
      );
    } else {
      //recorrer submenus hasta nuevo credito
      actor.attemptsTo(
          Click.on(PaginaPrincipal.MENU_NUEVO_CASO_FINANDINA),
          Click.on(PaginaPrincipal.MENU_NUEVO_CASO_FINANDINA_SOLICITUD_CREDITO),
          Click.on(PaginaPrincipal.MENU_NUEVO_CASO_SOLICITUD_CREDITO)
      );
    }

    //Seleccionar No para soporte digital y crear solicitud de credito
    actor.attemptsTo(WaitUntil.the(PaginaPrincipal.ENCABEZADO_DOCUMENTOS_NUEVO_CASO, isVisible())
        .forNoMoreThan(30).seconds());
    actor.attemptsTo(Click.on(PaginaPrincipal.RADIOBUTTON_NO_SOLICITU_CREDITO));
    actor.attemptsTo(Click.on(PaginaPrincipal.BUTTON_CREAR_SOLICITU_CREDITO));

    actor.attemptsTo(WaitUntil.the(PaginaNuevoCasoSolicitudCredito.ENCABEZADO_INFORMACION_BASICA, isVisible())
        .forNoMoreThan(30).seconds());
  }




  public static CrearNuevaSolicitudDeCredito enPagina() {
    return Tasks.instrumented(CrearNuevaSolicitudDeCredito.class);
  }
}
