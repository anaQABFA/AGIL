package com.co.finandina.stepdefinitions;

import static org.hamcrest.Matchers.equalTo;

import com.co.finandina.questions.ElLogoDeFinandinaEsVisible;
import com.co.finandina.tasks.InicioSesion;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;

public class InicioSesionStepDefinitions {

  @Dado("que se ingresa a la pagina web")
  public void queSeIngresaALaPaginaWeb() {

  }
  @Cuando("se realiza el inicio de sesion")
  public void seRealizaElInicioDeSesion() {
    OnStage.theActorInTheSpotlight().attemptsTo(InicioSesion.enPagina());
  }
  @Entonces("se valida que se muestre la pagina principal")
  public void seValidaQueSeMuestreLaPaginaPrincipal() {
    //Validar visivilidad del logo en la pagina principal
    OnStage.theActorInTheSpotlight().should(
        GivenWhenThen.seeThat(ElLogoDeFinandinaEsVisible.enPantalla(),
            equalTo(true))
    );
  }

}
