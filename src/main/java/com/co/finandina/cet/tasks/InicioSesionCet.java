package com.co.finandina.cet.tasks;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.cet.enums.DatosInicioSesionFF;
import com.co.finandina.userinterfaces.PaginaInicioSesion;
import com.co.finandina.userinterfaces.PaginaPrincipal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

/**
 * Inicio de sesión para el flujo CET, usando credenciales de DatosFF.xlsx.
 * Reutiliza los localizadores de PaginaInicioSesion y PaginaPrincipal del flujo Agil.
 */
public class InicioSesionCet implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    // Seleccionar dominio
    actor.attemptsTo(
        WaitUntil.the(PaginaInicioSesion.SELEC_DOMINIO, isVisible())
            .forNoMoreThan(30).seconds(),
        SelectFromOptions.byValue(DatosInicioSesionFF.DOMINIO.valor())
            .from(PaginaInicioSesion.SELEC_DOMINIO)
    );

    // Ingresar credenciales
    actor.attemptsTo(
        WaitUntil.the(PaginaInicioSesion.TXT_USUARIO, isVisible())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(DatosInicioSesionFF.USUARIO.valor())
            .into(PaginaInicioSesion.TXT_USUARIO),
        WaitUntil.the(PaginaInicioSesion.TXT_CONTRASENA, isVisible())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(DatosInicioSesionFF.CONTRASENA.valor())
            .into(PaginaInicioSesion.TXT_CONTRASENA),
        Click.on(PaginaInicioSesion.BTN_INGRESAR)
    );

    // Validar inicio de sesión
    actor.attemptsTo(
        WaitUntil.the(PaginaPrincipal.LOGO_FINANDINA, isVisible())
            .forNoMoreThan(30).seconds()
    );
  }

  public static InicioSesionCet enPagina() {
    return Tasks.instrumented(InicioSesionCet.class);
  }
}
