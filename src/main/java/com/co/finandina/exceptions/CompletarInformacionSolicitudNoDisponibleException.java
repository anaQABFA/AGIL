package com.co.finandina.exceptions;

public class CompletarInformacionSolicitudNoDisponibleException extends AssertionError {

  public CompletarInformacionSolicitudNoDisponibleException(String message) {
    super(message);
  }

  public static CompletarInformacionSolicitudNoDisponibleException conMensaje(String message) {
    return new CompletarInformacionSolicitudNoDisponibleException(message);
  }
}