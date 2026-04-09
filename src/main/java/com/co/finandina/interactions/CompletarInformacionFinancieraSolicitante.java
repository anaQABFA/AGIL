package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

import com.co.finandina.enums.DatosSolicitante;
import com.co.finandina.userinterfaces.MenuEditarSolicitante;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

public class CompletarInformacionFinancieraSolicitante implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    String totalActivos = DatosSolicitante.TOTAL_ACTIVOS.valor().trim();
    String gastosPersonales = DatosSolicitante.GASTO_PERSONAL.valor().trim();
    String totalPasivos = DatosSolicitante.TOTAL_PASIVOS.valor().trim();

   //Ir a informacion financiera
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.ENCABEZADO_CATEGORIA_INFORMACION_FINANCIERA_EDITAR_SOLICITANTE)
    );

    //LLenar total activos
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_TOTAL_ACTIVOS, isClickable())
            .forNoMoreThan(30).seconds()
    );
    actor.attemptsTo(
        Enter.theValue(totalActivos)
            .into(MenuEditarSolicitante.TXT_TOTAL_ACTIVOS),
        Enter.keyValues(Keys.ENTER)
            .into(MenuEditarSolicitante.TXT_TOTAL_ACTIVOS)
    );

    //LLenar gastos personales
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_GASTO_PERSONAL, isClickable())
            .forNoMoreThan(30).seconds()
    );
    actor.attemptsTo(
        Enter.theValue(gastosPersonales)
            .into(MenuEditarSolicitante.TXT_GASTO_PERSONAL),
        Enter.keyValues(Keys.ENTER)
            .into(MenuEditarSolicitante.TXT_GASTO_PERSONAL)
    );

    //LLenar total Pasivos
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_TOTAL_PASIVOS, isClickable())
            .forNoMoreThan(30).seconds()
    );
    actor.attemptsTo(
        Enter.theValue(totalPasivos)
            .into(MenuEditarSolicitante.TXT_TOTAL_PASIVOS),
        Enter.keyValues(Keys.ENTER)
            .into(MenuEditarSolicitante.TXT_TOTAL_PASIVOS)
    );
  }


  public static CompletarInformacionFinancieraSolicitante enPagina() {
    return Tasks.instrumented(CompletarInformacionFinancieraSolicitante.class);
  }
}