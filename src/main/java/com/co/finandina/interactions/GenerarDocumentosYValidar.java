package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.VariablesDeSesion;
import com.co.finandina.exceptions.CompletarInformacionSolicitudNoDisponibleException;
import com.co.finandina.userinterfaces.MenuEditarSolicitante;
import com.co.finandina.userinterfaces.PaginaBandejaEntrada;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.userinterfaces.PaginaPrincipal;
import com.co.finandina.utils.Espera;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

public class GenerarDocumentosYValidar implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    //Generar documentos
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.BTN_GENERAR_DOCUMENTOS, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.BTN_GENERAR_DOCUMENTOS)
    );

    long tiempoInicio = System.currentTimeMillis();
    long tiempoMaximoEspera = 60 * 1000; // 1 minuto

    //Validar que los documentos se generen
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


  public static GenerarDocumentosYValidar enPagina() {
    return Tasks.instrumented(GenerarDocumentosYValidar.class);
  }
}