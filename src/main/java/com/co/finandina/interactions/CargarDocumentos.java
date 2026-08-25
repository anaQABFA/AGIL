package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.utils.Espera;
import java.nio.file.Path;
import java.util.List;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actions.Upload;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class CargarDocumentos implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.RADIOBUTTON_NO_REASIGNAR_ACTIVIDAD, isClickable())
            .forNoMoreThan(30).seconds(),
        Scroll.to(PaginaCompletarInformacionSolicitud.RADIOBUTTON_NO_REASIGNAR_ACTIVIDAD),
        Click.on(PaginaCompletarInformacionSolicitud.RADIOBUTTON_NO_REASIGNAR_ACTIVIDAD)
    );

    cargarSoporteDocumentos(actor);

    actor.attemptsTo(
        Enter.theValue("ok").into(PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD)
    );
  }

  private <T extends Actor> void cargarSoporteDocumentos(T actor) {
    // Reutiliza la lógica robusta de resolución de ruta
    String rutaArchivo = AgregarSolicitante.resolverRutaArchivo("Dummy.pdf");

    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_ABRIR_SUBIR_DOCUMENTOS, isVisible())
            .forNoMoreThan(30).seconds()
    );

    int cantidadBotones = PaginaCompletarInformacionSolicitud.BTN_ABRIR_SUBIR_DOCUMENTOS
        .resolveAllFor(actor).size();

    if (cantidadBotones == 0) {
      throw new IllegalStateException("No se encontraron botones para cargar documentos.");
    }

    for (int i = 0; i < cantidadBotones; i++) {
      // Re-resolver en cada iteración para evitar StaleElementReferenceException
      List<WebElementFacade> botones = PaginaCompletarInformacionSolicitud.BTN_ABRIR_SUBIR_DOCUMENTOS
          .resolveAllFor(actor);

      if (i >= botones.size()) break;

      WebElementFacade boton = botones.get(i);
      if (boton.isVisible() && boton.isClickable()) {
        boton.click();

        actor.attemptsTo(
            WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_SUBIR_SOPORTE, isVisible())
                .forNoMoreThan(30).seconds(),
            Upload.theFile(Path.of(rutaArchivo))
                .to(PaginaCompletarInformacionSolicitud.BTN_SUBIR_SOPORTE),
            Click.on(PaginaCompletarInformacionSolicitud.BTN_CONFIRMAR_SUBIR_SOPORTE)
        );

        // Pequeña pausa para que el DOM se estabilice antes del siguiente botón
        Espera.unSegundo();
      }
    }
  }

  public static CargarDocumentos enPagina() {
    return Tasks.instrumented(CargarDocumentos.class);
  }
}
