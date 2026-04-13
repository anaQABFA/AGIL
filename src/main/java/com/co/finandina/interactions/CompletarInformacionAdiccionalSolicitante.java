package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

import com.co.finandina.userinterfaces.MenuEditarSolicitante;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class CompletarInformacionAdiccionalSolicitante implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
   //Ir a informacion adicional
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.ENCABEZADO_CATEGORIA_INFORMACION_ADICIONAL_EDITAR_SOLICITANTE)
    );

    //Responder no las respuestas
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.RADIOBUTTON_NO_PREGUNTA_B, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_PREGUNTA_B),
        WaitUntil.the(MenuEditarSolicitante.RADIOBUTTON_NO_PREGUNTA_C, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_PREGUNTA_C),
        WaitUntil.the(MenuEditarSolicitante.RADIOBUTTON_NO_PREGUNTA_RESIDENTE_EE, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_PREGUNTA_RESIDENTE_EE),
        WaitUntil.the(MenuEditarSolicitante.RADIOBUTTON_NO_PREGUNTA_RESIDENTE_PAIS_DIFERENTE, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_PREGUNTA_RESIDENTE_PAIS_DIFERENTE)
    );

    //Guardar
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.BTN_GUARDAR, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.BTN_GUARDAR)
    );
  }


  public static CompletarInformacionAdiccionalSolicitante enPagina() {
    return Tasks.instrumented(CompletarInformacionAdiccionalSolicitante.class);
  }
}