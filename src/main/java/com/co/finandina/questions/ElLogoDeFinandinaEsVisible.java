package com.co.finandina.questions;

import com.co.finandina.userinterfaces.PaginaPrincipal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ElLogoDeFinandinaEsVisible implements Question<Boolean> {

  @Override
  public Boolean answeredBy(Actor actor) {
    return PaginaPrincipal.LOGO_FINANDINA
        .resolveFor(actor)
        .isVisible();
  }

  public static ElLogoDeFinandinaEsVisible enPantalla() {
    return new ElLogoDeFinandinaEsVisible();
  }
}
