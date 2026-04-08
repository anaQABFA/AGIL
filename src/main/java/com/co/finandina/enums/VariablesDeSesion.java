package com.co.finandina.enums;

public enum VariablesDeSesion {

    NUMERO_SOLICITUD("numeroSolicitud");

  private final String texto;

  VariablesDeSesion(String texto) {
    this.texto = texto;
  }

  public String getTexto() {
    return texto;
  }
}
