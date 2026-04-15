package com.co.finandina.enums;

public enum MensajesEstadosValidacion {

    MSJ_FABRICA_CREDITO("En Proceso de Fábrica de Crédito");

  private final String texto;

  MensajesEstadosValidacion(String texto) {
    this.texto = texto;
  }

  public String getTexto() {
    return texto;
  }
}
