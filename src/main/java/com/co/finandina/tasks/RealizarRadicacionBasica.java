package com.co.finandina.tasks;

import com.co.finandina.interactions.AgregarProducto;
import com.co.finandina.interactions.AgregarSolicitante;
import com.co.finandina.interactions.CargarDocumentos;
import com.co.finandina.interactions.CompletarInformacionSolicitudProducto;
import com.co.finandina.interactions.CrearNuevaSolicitudDeCredito;
import com.co.finandina.interactions.EsperarProcesamientoActividadesTrasCompletarInformacionAdicional;
import com.co.finandina.interactions.IrACompletarInformacionBandejaEntrada;
import com.co.finandina.interactions.ReasignarYAbrirAnalizarSolicitud;
import com.co.finandina.interactions.TerminarEdiccionDelProducto;
import com.co.finandina.interactions.TerminarEdiccionDelSolicitate;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

public class RealizarRadicacionBasica implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {

    // 1. Ir a crear nueva solicitud de crédito
    actor.attemptsTo(CrearNuevaSolicitudDeCredito.enPagina());

    // 2. Agregar producto
    actor.attemptsTo(AgregarProducto.enPagina());

    // 3. Agregar solicitante (Cliente-Vehículo)
    actor.attemptsTo(AgregarSolicitante.enPagina());

    // 4. Ir a bandeja de entrada a completar información solicitud
    actor.attemptsTo(IrACompletarInformacionBandejaEntrada.complementarInformacionSolicitud());

    // 5. Completar información solicitud (editar solicitante)
    actor.attemptsTo(CompletarInformacionSolicitudProducto.enPagina());

    // 6. Dar siguiente y esperar procesamiento de actividades
    actor.attemptsTo(EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.conConfirmacion());

    // 7. Terminar edición Solicitante (Información Básica, Contacto) y generar Documento
    actor.attemptsTo(TerminarEdiccionDelSolicitate.enPagina());

    // 8. Terminar edición Producto y generar Documento
    actor.attemptsTo(TerminarEdiccionDelProducto.enPagina());

    // 9. Dar siguiente y esperar procesamiento de actividades
    actor.attemptsTo(EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.conConfirmacion());

    // 10. Llenar trazabilidad y dar siguiente esperando procesamiento
    actor.attemptsTo(
        Enter.theValue("ok").into(PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD)
    );
    actor.attemptsTo(EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.conConfirmacion());

    // 11. Cargar documentos y llenar observación
    actor.attemptsTo(CargarDocumentos.enPagina());

    // 12. Esperar fin del procesamiento (sin confirmación)
    actor.attemptsTo(EsperarProcesamientoActividadesTrasCompletarInformacionAdicional.sinConfirmacion());

    // 13. Reasignar actividad "Analizar Solicitud" al usuario qs_qa y abrir la actividad
    actor.attemptsTo(ReasignarYAbrirAnalizarSolicitud.enPagina());
  }

  public static RealizarRadicacionBasica enPagina() {
    return Tasks.instrumented(RealizarRadicacionBasica.class);
  }
}
