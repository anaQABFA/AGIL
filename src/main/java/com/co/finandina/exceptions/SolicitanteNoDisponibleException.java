package com.co.finandina.exceptions;

public class SolicitanteNoDisponibleException extends RuntimeException {

  public SolicitanteNoDisponibleException(String message) {
    super(message);
  }

  public SolicitanteNoDisponibleException(String message, Throwable cause) {
    super(message, cause);
  }
}