package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.userinterfaces.PaginaNuevoCasoSolicitudCredito;
import com.co.finandina.userinterfaces.PaginaPrincipal;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.interactions.Pause;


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

    //Validar si aparece validacion de documento digital y esperar aparesca encabezado informacion basica
    gestionarPantallaOpcionalDocumentos(actor);
  }

  private <T extends Actor> void gestionarPantallaOpcionalDocumentos(T actor) {
    int segundosMaximos = 30;

    for (int i = 0; i < segundosMaximos; i++) {
      boolean modalDocumentosVisible =
          PaginaPrincipal.ENCABEZADO_DOCUMENTOS_NUEVO_CASO.resolveFor(actor).isPresent()
              && PaginaPrincipal.ENCABEZADO_DOCUMENTOS_NUEVO_CASO.resolveFor(actor).isVisible();

      boolean informacionBasicaVisible =
          PaginaNuevoCasoSolicitudCredito.ENCABEZADO_INFORMACION_BASICA.resolveFor(actor).isPresent()
              && PaginaNuevoCasoSolicitudCredito.ENCABEZADO_INFORMACION_BASICA.resolveFor(actor).isVisible();

      if (modalDocumentosVisible) {
        actor.attemptsTo(
            Click.on(PaginaPrincipal.RADIOBUTTON_NO_SOLICITU_CREDITO),
            Click.on(PaginaPrincipal.BUTTON_CREAR_SOLICITU_CREDITO),
            WaitUntil.the(PaginaNuevoCasoSolicitudCredito.ENCABEZADO_INFORMACION_BASICA, isVisible())
                .forNoMoreThan(30).seconds()
        );
        return;
      }

      if (informacionBasicaVisible) {
        return;
      }

      Espera.unSegundo();
    }

    throw new IllegalStateException(
        "No apareció ni el encabezado de documentos ni el encabezado de información básica."
    );
  }


  public static CrearNuevaSolicitudDeCredito enPagina() {
    return Tasks.instrumented(CrearNuevaSolicitudDeCredito.class);
  }
}
