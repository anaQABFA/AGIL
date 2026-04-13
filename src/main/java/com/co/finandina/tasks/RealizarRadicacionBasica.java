package com.co.finandina.tasks;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosInicioSesion;
import com.co.finandina.interactions.AgregarProducto;
import com.co.finandina.interactions.AgregarSolicitante;
import com.co.finandina.interactions.CompletarInformacionSolicitudProducto;
import com.co.finandina.interactions.CrearNuevaSolicitudDeCredito;
import com.co.finandina.interactions.EsperarProcesamientoActividadesTrasCompletarInformacionAdicional;
import com.co.finandina.interactions.IrACompletarInformacionBandejaEntrada;
import com.co.finandina.interactions.TerminarEdiccionDelProducto;
import com.co.finandina.interactions.TerminarEdiccionDelSolicitate;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.userinterfaces.PaginaInicioSesion;
import com.co.finandina.userinterfaces.PaginaPrincipal;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class RealizarRadicacionBasica implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    //Ir a crear nueva solicitud de credito
    actor.attemptsTo(CrearNuevaSolicitudDeCredito.enPagina());

    //Agregar producto
    actor.attemptsTo(AgregarProducto.enPagina());

    //agregar solicitante(Cliente-Vehiculo)
    actor.attemptsTo(AgregarSolicitante.enPagina());

    //Ir a bandeja de entrada a editar solicitantes
    actor.attemptsTo(IrACompletarInformacionBandejaEntrada.complementarInformacionSolicitud());

    //Completar informacion solicitud editar solicitante
    actor.attemptsTo(CompletarInformacionSolicitudProducto.enPagina());

    //dar siguiente y esperar que se procesen las actividades
    actor.attemptsTo(EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.enPagina());

    //Terminar de editar Solicitante(Informacion Basica, Informacion de contacto y estado de solud) y generar Documento
    actor.attemptsTo(TerminarEdiccionDelSolicitate.enPagina());

    //Terminar de editar producto y generar documento
    actor.attemptsTo(TerminarEdiccionDelProducto.enPagina());

    //Dar sigueinte y esperar que se procesen las actividades
    actor.attemptsTo(EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.enPagina());

    //llenar trazabilidad y dar siguiente esperando procesamiento de actividades
    actor.attemptsTo(
        Enter.theValue("ok")
            .into(PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD)
    );
    actor.attemptsTo(EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.enPagina());

    //cargar archivo y llenar observacion en el submenu de documentos

    //Validar fin del proceso
  }

  public static RealizarRadicacionBasica enPagina() {
    return Tasks.instrumented(RealizarRadicacionBasica.class);
  }
}
