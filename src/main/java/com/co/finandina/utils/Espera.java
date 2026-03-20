package com.co.finandina.utils;

public class Espera {

  private Espera() {
    // Evita instanciación
  }

  public static void unSegundo() {
    esperar(1);
  }

  public static void diezSegundos() {
    esperar(10);
  }

  public static void treintaSegundos() {
    esperar(30);
  }

  public static void esperar(int segundos) {
    try {
      Thread.sleep(segundos * 1000L);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("La espera fue interrumpida", e);
    }
  }
}