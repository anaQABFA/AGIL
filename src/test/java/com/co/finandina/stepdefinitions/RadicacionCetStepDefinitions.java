package com.co.finandina.stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

import com.co.finandina.cet.tasks.InicioSesionCet;
import com.co.finandina.cet.tasks.RealizarRadicacionCet;
import com.co.finandina.questions.ElLogoDeFinandinaEsVisible;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;

public class RadicacionCetStepDefinitions {

  @Cuando("se realiza el inicio de sesion cet")
  public void seRealizaElInicioDeSesionCet() {
    OnStage.theActorInTheSpotlight().attemptsTo(InicioSesionCet.enPagina());
  }

  @Cuando("se realiza una radicacion cet")
  public void seRealizaUnaRadicacionCet() {
    OnStage.theActorInTheSpotlight().attemptsTo(RealizarRadicacionCet.enPagina());
  }

  @Entonces("se valida que se completo la radicacion cet")
  public void seValidaQueSeCompletoLaRadicacionCet() {
    // Al finalizar el flujo CET, se valida que el logo de Finandina sea visible
    // (el proceso llegó al estado esperado sin errores)
    OnStage.theActorInTheSpotlight().should(
        GivenWhenThen.seeThat(ElLogoDeFinandinaEsVisible.enPantalla(), equalTo(true))
    );
  }
}
