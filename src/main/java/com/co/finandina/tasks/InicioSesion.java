package com.co.finandina.tasks;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosInicioSesion;
import com.co.finandina.userinterfaces.PaginaInicioSesion;
import com.co.finandina.userinterfaces.PaginaPrincipal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class InicioSesion implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    //Seleccionar domino
    actor.attemptsTo(WaitUntil.the(PaginaInicioSesion.SELEC_DOMINIO, isVisible())
        .forNoMoreThan(30).seconds());
    actor.attemptsTo(SelectFromOptions.byValue(DatosInicioSesion.DOMINIO.valor())
        .from(PaginaInicioSesion.SELEC_DOMINIO));

    //Ingresar credenciales
    actor.attemptsTo(WaitUntil.the(PaginaInicioSesion.TXT_USUARIO, isVisible())
        .forNoMoreThan(30).seconds());
    actor.attemptsTo(Enter.theValue(DatosInicioSesion.USUARIO.valor())
        .into(PaginaInicioSesion.TXT_USUARIO));
    actor.attemptsTo(WaitUntil.the(PaginaInicioSesion.TXT_CONTRASENA, isVisible())
        .forNoMoreThan(30).seconds());
    actor.attemptsTo(Enter.theValue(DatosInicioSesion.CONTRASENA.valor())
        .into(PaginaInicioSesion.TXT_CONTRASENA));
    actor.attemptsTo(Click.on(PaginaInicioSesion.BTN_INGRESAR));

    //Validar inicio de sesion
    actor.attemptsTo(WaitUntil.the(PaginaPrincipal.LOGO_FINANDINA, isVisible())
        .forNoMoreThan(30).seconds());
  }

  public static InicioSesion enPagina() {
    return Tasks.instrumented(InicioSesion.class);
  }
}
