package com.co.finandina.questions;

import com.co.finandina.userinterfaces.PaginaAdminCasos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class AnalizarSolicitudEstaAbierta implements Question<Boolean> {

  @Override
  public Boolean answeredBy(Actor actor) {
    return PaginaAdminCasos.LINK_ANALIZAR_SOLICITUD
        .resolveAllFor(actor)
        .stream()
        .anyMatch(el -> {
          try { return el.isVisible(); } catch (Exception e) { return false; }
        });
  }

  public static AnalizarSolicitudEstaAbierta enPantalla() {
    return new AnalizarSolicitudEstaAbierta();
  }
}
