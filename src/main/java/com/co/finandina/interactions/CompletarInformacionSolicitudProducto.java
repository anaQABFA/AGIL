package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.userinterfaces.MenuEditarSolicitante;
import com.co.finandina.userinterfaces.PaginaBandejaEntrada;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class CompletarInformacionSolicitudProducto implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    //Se valida que aparesca el boton Editar Solicitante
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_SOLICITANTE, isVisible())
            .forNoMoreThan(30).seconds()
    );
    //Se selecciona la fila para editar y se da click en editar (con reintento anti-stale)
    actor.attemptsTo(
        Scroll.to(PaginaCompletarInformacionSolicitud.FILA_INFORMACION_SOLICITANTE)
    );
    Espera.clickFilaTablaConReintento(actor, PaginaCompletarInformacionSolicitud.FILA_INFORMACION_SOLICITANTE);
    Espera.clickConReintento(actor, PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_SOLICITANTE);

    //Validar Se abra menu editar solicitante
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.ENCABEZADO_EDITAR_SOLICITANTES, isVisible())
            .forNoMoreThan(30).seconds()
    );

    //Maximizar menu editar solicitante
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.BTN_MAXIMIZAR_MENU_EDITAR_SOLICITANTE)
    );

    //Validar se muetren las categorias
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.ENCABEZADO_CATEGORIA_INFORMACION_BASICA_EDITAR_SOLICITANTE, isVisible())
            .forNoMoreThan(30).seconds()
    );

    //LLenar informacion basica solicitante
    actor.attemptsTo(
        CompletarInformacionBasicaSolicitante.enPagina()
    );

    //LLenar actividad economica
    actor.attemptsTo(
        CompletarActividadEconomicaSolicitante.enPagina()
    );

    //Llenar actividad financiera
    actor.attemptsTo(
        CompletarInformacionFinancieraSolicitante.enPagina()
    );

    //Llenar Informacion adiccional solicitante
    actor.attemptsTo(
        CompletarInformacionAdiccionalSolicitante.enPagina()
    );

    //LLenar Informacion addicional Producto
    actor.attemptsTo(
        CompletarInformacionAdiccionalProducto.enPagina()
    );


  }


  public static CompletarInformacionSolicitudProducto enPagina() {
    return Tasks.instrumented(CompletarInformacionSolicitudProducto.class);
  }
}
