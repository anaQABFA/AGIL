package com.co.finandina.stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

import com.co.finandina.questions.ElLogoDeFinandinaEsVisible;
import com.co.finandina.questions.ValidarEstadoTransacionFabricaDeCredito;
import com.co.finandina.tasks.InicioSesion;
import com.co.finandina.tasks.RealizarRadicacionBasica;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;

public class RadicacionStepDefinitions {

  @Cuando("se realiza una radicacion basica")
  public void seRealizaUnaRadicacionBasica() {
    OnStage.theActorInTheSpotlight().attemptsTo(
        RealizarRadicacionBasica.enPagina()
    );
  }
  @Entonces("se valida que complete la radicacion")
  public void seValidaQueCompleteLaRadicacion() {
    OnStage.theActorInTheSpotlight().should(
        seeThat(ValidarEstadoTransacionFabricaDeCredito.esCorrecto())
    );
  }


}
