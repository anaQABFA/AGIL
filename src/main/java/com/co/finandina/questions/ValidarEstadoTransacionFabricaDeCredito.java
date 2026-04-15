package com.co.finandina.questions;

import com.co.finandina.enums.MensajesEstadosValidacion;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidarEstadoTransacionFabricaDeCredito implements Question<Boolean> {

  private static final String ESTADO_ESPERADO = MensajesEstadosValidacion.MSJ_FABRICA_CREDITO.getTexto();

  @Override
  public Boolean answeredBy(Actor actor) {
    String estadoActual = PaginaCompletarInformacionSolicitud.TXT_ESTADO_TRANSACCION
        .resolveFor(actor)
        .getText()
        .trim();

    return estadoActual.contains(ESTADO_ESPERADO);
  }

  public static ValidarEstadoTransacionFabricaDeCredito esCorrecto() {
    return new ValidarEstadoTransacionFabricaDeCredito();
  }
}