package com.co.finandina.utils;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.StaleElementReferenceException;

public class Espera {

  private static final int MAX_REINTENTOS   = 5;
  private static final int PAUSA_MS         = 800;

  private Espera() {}

  public static void unSegundo()    { esperar(1); }
  public static void dosSegundos()   { esperar(2); }
  public static void tresSegundos() { esperar(3); }

  public static void esperar(int segundos) {
    try { Thread.sleep(segundos * 1000L); }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("Espera interrumpida", e);
    }
  }

  /**
   * Espera hasta timeoutSegundos a que el Target sea visible Y responda sin
   * StaleElementReferenceException dos veces seguidas.
   * Esto garantiza que el DOM ya terminó de renderizar antes de interactuar.
   */
  public static void esperarElementoEstable(Actor actor, Target target, int timeoutSegundos) {
    long fin = System.currentTimeMillis() + timeoutSegundos * 1000L;
    int estabilidadConsecutiva = 0;

    while (System.currentTimeMillis() < fin) {
      try {
        WebElementFacade el = target.resolveFor(actor);
        if (el.isPresent() && el.isVisible()) {
          estabilidadConsecutiva++;
          if (estabilidadConsecutiva >= 2) return; // estable dos lecturas seguidas
        } else {
          estabilidadConsecutiva = 0;
        }
      } catch (StaleElementReferenceException e) {
        estabilidadConsecutiva = 0; // DOM cambió, reiniciar conteo
      }
      pausa(300);
    }
    // Si llegó aquí es porque nunca fue estable — lanzar error descriptivo
    throw new IllegalStateException(
        "El elemento '" + target + "' no se estabilizó en " + timeoutSegundos + " segundos.");
  }

  /**
   * Click con re-resolución del elemento en cada intento.
   * Cubre StaleElementReferenceException causado por re-renders de Bizagi.
   */
  public static void clickConReintento(Actor actor, Target target) {
    StaleElementReferenceException ultimoError = null;
    for (int i = 0; i < MAX_REINTENTOS; i++) {
      try {
        if (i > 0) pausa(PAUSA_MS);
        target.resolveFor(actor).click();
        return;
      } catch (StaleElementReferenceException e) {
        ultimoError = e;
      }
    }
    throw new IllegalStateException(
        "El elemento '" + target + "' seguía stale tras " + MAX_REINTENTOS + " intentos.",
        ultimoError);
  }

  /**
   * Click en la primera fila visible de una tabla (anti-stale para tablas Bizagi).
   */
  public static void clickFilaTablaConReintento(Actor actor, Target targetFila) {
    StaleElementReferenceException ultimoError = null;
    for (int i = 0; i < MAX_REINTENTOS; i++) {
      try {
        if (i > 0) pausa(PAUSA_MS);
        WebElementFacade fila = targetFila.resolveFor(actor);
        if (fila.isPresent() && fila.isVisible()) {
          fila.click();
          return;
        }
        pausa(PAUSA_MS);
      } catch (StaleElementReferenceException e) {
        ultimoError = e;
      }
    }
    throw new IllegalStateException(
        "La fila '" + targetFila + "' no pudo ser clickeada tras " + MAX_REINTENTOS + " intentos.",
        ultimoError);
  }

  /**
   * Lee el texto de un Target de forma robusta ante StaleElementReferenceException.
   */
  public static String obtenerTextoConReintento(Actor actor, Target target) {
    StaleElementReferenceException ultimoError = null;
    for (int i = 0; i < MAX_REINTENTOS; i++) {
      try {
        if (i > 0) pausa(PAUSA_MS);
        return target.resolveFor(actor).getText().trim();
      } catch (StaleElementReferenceException e) {
        ultimoError = e;
      }
    }
    throw new IllegalStateException(
        "No se pudo leer texto de '" + target + "' tras " + MAX_REINTENTOS + " intentos.",
        ultimoError);
  }

  private static void pausa(int ms) {
    try { Thread.sleep(ms); }
    catch (InterruptedException e) { Thread.currentThread().interrupt(); }
  }
}
