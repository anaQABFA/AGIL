package com.co.finandina.questions;

import com.co.finandina.enums.MensajesEstadosValidacion;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidarEstadoTransacionFabricaDeCredito implements Question<Boolean> {

  private static final String ESTADO_ESPERADO =
      MensajesEstadosValidacion.MSJ_FABRICA_CREDITO.getTexto();

  @Override
  public Boolean answeredBy(Actor actor) {
    // Usar reintento anti-stale para leer el estado final
    String estadoActual = Espera.obtenerTextoConReintento(
        actor, PaginaCompletarInformacionSolicitud.TXT_ESTADO_TRANSACCION
    );
    return estadoActual.contains(ESTADO_ESPERADO);
  }

  public static ValidarEstadoTransacionFabricaDeCredito esCorrecto() {
    return new ValidarEstadoTransacionFabricaDeCredito();
  }
}
