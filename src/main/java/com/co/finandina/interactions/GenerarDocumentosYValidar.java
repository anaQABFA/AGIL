package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

import com.co.finandina.userinterfaces.MenuEditarSolicitante;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class GenerarDocumentosYValidar implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    // Generar documentos
    darClickATodosLosBotonesGenerarDocumentos(actor);

    long tiempoInicio = System.currentTimeMillis();
    long tiempoMaximoEspera = 60 * 1000; // 1 minuto

    // Validar que los documentos se generen
    while (System.currentTimeMillis() - tiempoInicio < tiempoMaximoEspera) {
      boolean alMenosUnDocumentoVisible = MenuEditarSolicitante.DOCUMENTOS_GENERADOS
          .resolveAllFor(actor)
          .stream()
          .anyMatch(elemento -> elemento.isVisible());

      if (alMenosUnDocumentoVisible) {
        return;
      }

      Espera.unSegundo();
    }

    throw new IllegalStateException(
        "No se generaron documentos visibles después de hacer click en 'Generar documentos'."
    );
  }

  private <T extends Actor> void darClickATodosLosBotonesGenerarDocumentos(T actor) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.BTN_GENERAR_DOCUMENTOS, isClickable())
            .forNoMoreThan(30).seconds()
    );

    int cantidadBotones = MenuEditarSolicitante.BTN_GENERAR_DOCUMENTOS
        .resolveAllFor(actor)
        .size();

    if (cantidadBotones == 0) {
      throw new IllegalStateException(
          "No se encontraron botones 'Generar documentos' para ejecutar la acción."
      );
    }

    for (int i = 0; i < cantidadBotones; i++) {
      var botonesGenerar = MenuEditarSolicitante.BTN_GENERAR_DOCUMENTOS.resolveAllFor(actor);
      var boton = botonesGenerar.get(i);

      if (boton.isVisible() && boton.isClickable()) {
        boton.click();
      }
    }
  }

  public static GenerarDocumentosYValidar enPagina() {
    return Tasks.instrumented(GenerarDocumentosYValidar.class);
  }
}