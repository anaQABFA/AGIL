package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

import com.co.finandina.userinterfaces.MenuEditarSolicitante;
import com.co.finandina.utils.Espera;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.StaleElementReferenceException;

public class GenerarDocumentosYValidar implements Task {

  private static final long TIMEOUT_GENERACION_MS = 60_000;

  @Override
  public <T extends Actor> void performAs(T actor) {
    darClickATodosLosBotonesGenerarDocumentos(actor);

    long inicio = System.currentTimeMillis();
    while (System.currentTimeMillis() - inicio < TIMEOUT_GENERACION_MS) {
      try {
        boolean visible = MenuEditarSolicitante.DOCUMENTOS_GENERADOS
            .resolveAllFor(actor)
            .stream()
            .anyMatch(WebElementFacade::isVisible);
        if (visible) return;
      } catch (StaleElementReferenceException ignored) {
        // DOM actualizándose, re-intentar
      }
      Espera.unSegundo();
    }
    throw new IllegalStateException(
        "No se generaron documentos visibles después de " + (TIMEOUT_GENERACION_MS / 1000) + " segundos."
    );
  }

  private <T extends Actor> void darClickATodosLosBotonesGenerarDocumentos(T actor) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.BTN_GENERAR_DOCUMENTOS, isClickable())
            .forNoMoreThan(30).seconds()
    );

    int cantidad = MenuEditarSolicitante.BTN_GENERAR_DOCUMENTOS.resolveAllFor(actor).size();
    if (cantidad == 0) {
      throw new IllegalStateException("No se encontraron botones 'Generar documentos'.");
    }

    for (int i = 0; i < cantidad; i++) {
      // Re-resolver en cada iteración para evitar StaleElementReferenceException
      var botones = MenuEditarSolicitante.BTN_GENERAR_DOCUMENTOS.resolveAllFor(actor);
      if (i >= botones.size()) break;
      var boton = botones.get(i);
      if (boton.isVisible() && boton.isClickable()) {
        try {
          boton.click();
        } catch (StaleElementReferenceException e) {
          // Reintentar una vez
          MenuEditarSolicitante.BTN_GENERAR_DOCUMENTOS.resolveAllFor(actor)
              .stream().filter(b -> b.isVisible() && b.isClickable())
              .findFirst().ifPresent(WebElementFacade::click);
        }
      }
    }
  }

  public static GenerarDocumentosYValidar enPagina() {
    return Tasks.instrumented(GenerarDocumentosYValidar.class);
  }
}
