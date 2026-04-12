package com.co.finandina.interactions;


import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class TerminarEdiccionDelSolicitate implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {

    boolean trazabilidadVisible = PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD
        .resolveAllFor(actor)
        .stream()
        .anyMatch(elemento -> elemento.isVisible());

    if (trazabilidadVisible == false) {
      //Validar aparesca el estado completar informacion adiccional
      IrACompletarInformacionBandejaEntrada.completarInformacionAdicional();
    }

    // Editar participante
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD, isVisible())
            .forNoMoreThan(30).seconds()
    );

    // Llenar informacion Basica

    // Llenar Informacion de contacto

    // Llenar estado de solicitud
  }

  public static TerminarEdiccionDelSolicitate enPagina() {
    return Tasks.instrumented(TerminarEdiccionDelSolicitate.class);
  }
}