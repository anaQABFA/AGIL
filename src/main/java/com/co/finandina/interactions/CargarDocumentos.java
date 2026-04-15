package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.userinterfaces.MenuAgregarSolicitante;
import com.co.finandina.userinterfaces.MenuEditarSolicitante;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.utils.Espera;
import java.nio.file.Path;
import java.nio.file.Paths;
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
    //Click en no reasignar actividad
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.RADIOBUTTON_NO_REASIGNAR_ACTIVIDAD, isClickable())
            .forNoMoreThan(30).seconds(),
        Scroll.to(PaginaCompletarInformacionSolicitud.RADIOBUTTON_NO_REASIGNAR_ACTIVIDAD),
        Click.on(PaginaCompletarInformacionSolicitud.RADIOBUTTON_NO_REASIGNAR_ACTIVIDAD)
    );

    //logica para cargar documentos dummys
    cargarSoporteDocumentos(actor);

    //LLenar campo observacion
    actor.attemptsTo(
        Enter.theValue("ok")
            .into(PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD)
    );
  }

  private <T extends Actor> void cargarSoporteDocumentos(T actor) {
    String rutaArchivo = Paths.get("src", "test", "resources", "data", "Dummy.pdf")
        .toAbsolutePath()
        .toString();

    // Esperar a que exista al menos un botón para abrir la carga de documentos
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_ABRIR_SUBIR_DOCUMENTOS, isVisible())
            .forNoMoreThan(30).seconds()
    );

    //Contar cuantos botones para subir documentos se encontraron
    int cantidadBotones = PaginaCompletarInformacionSolicitud.BTN_ABRIR_SUBIR_DOCUMENTOS
        .resolveAllFor(actor)
        .size();

    if (cantidadBotones == 0) {
      throw new IllegalStateException(
          "No se encontraron botones para abrir la carga de documentos."
      );
    }

    //Subir archivos por cada documento encontrado
    for (int i = 0; i < cantidadBotones; i++) {
      List<WebElementFacade> botonesSubirDocumentos = PaginaCompletarInformacionSolicitud.BTN_ABRIR_SUBIR_DOCUMENTOS
          .resolveAllFor(actor);

      WebElementFacade botonActual = botonesSubirDocumentos.get(i);

      if (botonActual.isVisible() && botonActual.isClickable()) {
        botonActual.click();

        actor.attemptsTo(
            WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_SUBIR_SOPORTE, isVisible())
                .forNoMoreThan(30).seconds(),
            Upload.theFile(Path.of(rutaArchivo)).to(PaginaCompletarInformacionSolicitud.BTN_SUBIR_SOPORTE),
            Click.on(PaginaCompletarInformacionSolicitud.BTN_CONFIRMAR_SUBIR_SOPORTE)
        );
      }
    }
  }

  public static CargarDocumentos enPagina() {
    return Tasks.instrumented(CargarDocumentos.class);
  }
}