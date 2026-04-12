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

public class CompletarActividadEconomicaSolicitante implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    String tipoContrato = DatosSolicitante.TIPO_CONTRATO.valor().trim();
    String fechaInicioActividad = DatosSolicitante.FECHA_INICIO_ACTIVIDAD.valor().trim();
    String fechaIngresoTrabajoActual = DatosSolicitante.FECHA_INGRESO_TRABAJO_ACTUAL.valor().trim();
    String fechaIngresoTrabajoAnterior = DatosSolicitante.FECHA_INGRESO_TRABAJO_ANTERIOR.valor().trim();
    String fechafinalizacionTrabajonterior = DatosSolicitante.FECHA_FINALIZACION_TRABAJO_ANTERIOR.valor().trim();
    String empleadorAnterior = DatosSolicitante.EMPLEADOR_ANTERIOR.valor().trim();
    String tipoProfesion = DatosSolicitante.TIPO_PROFESION.valor().trim();
    String tipoOcupacion = DatosSolicitante.TIPO_OCUPACION.valor().trim();
    String tipoCiiu = DatosSolicitante.TIPO_CIIU.valor().trim();
    String tipoSectorEconomico = DatosSolicitante.TIPO_SECTOR_ECONOMICO.valor().trim();

    irACategoriaActividadEconomica(actor);
    seleccionarTipoContrato(actor, tipoContrato);
    ingresarFechaInicioActividad(actor, fechaInicioActividad);
    ingresarFechaIngresoTrabajoActual(actor, fechaIngresoTrabajoActual);
    ingresarTipoProfesion(actor, tipoProfesion);
    ingresarTipoOcupacion(actor, tipoOcupacion);
    seleccionarTipoCiiu(actor, tipoCiiu);
    seleccionarTipoSectorEconomico(actor, tipoSectorEconomico);
//    ingresarFechaIngresoTrabajoAnterior(actor, fechaIngresoTrabajoAnterior);
//    ingresarFechaFinalizacionTrabajoAnterior(actor, fechafinalizacionTrabajonterior);
//    ingresarEmpleadorAnterior(actor, empleadorAnterior);
  }

  private <T extends Actor> void irACategoriaActividadEconomica(T actor) {
    actor.attemptsTo(
        WaitUntil.the(
                MenuEditarSolicitante.ENCABEZADO_CATEGORIA_ACTIVIDAD_ECONOMICA_EDITAR_SOLICITANTE,
                isClickable()
            )
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.ENCABEZADO_CATEGORIA_ACTIVIDAD_ECONOMICA_EDITAR_SOLICITANTE)
    );
  }

  private <T extends Actor> void seleccionarTipoContrato(T actor, String tipoContrato) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_TIPO_CONTRATO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.SELECTOR_TIPO_CONTRATO)
    );

    switch (tipoContrato) {
      case "Indefinido":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_INDEFINIDO_TIPO_CONTRATO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Tipo de contrato no soportado para solicitante: " + tipoContrato
        );
    }
  }

  private <T extends Actor> void ingresarFechaInicioActividad(T actor, String fechaInicioActividad) {
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_FECHA_INICIO_ACTIVIDAD, isClickable())
            .forNoMoreThan(30).seconds());
    MenuEditarSolicitante.TXT_FECHA_INICIO_ACTIVIDAD.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(fechaInicioActividad)
            .into(MenuEditarSolicitante.TXT_FECHA_INICIO_ACTIVIDAD),
        Enter.keyValues(Keys.TAB)
            .into(MenuEditarSolicitante.TXT_FECHA_INICIO_ACTIVIDAD)
    );
  }

  private <T extends Actor> void ingresarFechaIngresoTrabajoActual(T actor, String fechaIngresoTrabajoActual) {
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_FECHA_INGRESO_TRABAJO_ACTUAL, isClickable())
            .forNoMoreThan(30).seconds());
    MenuEditarSolicitante.TXT_FECHA_INGRESO_TRABAJO_ACTUAL.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(fechaIngresoTrabajoActual)
            .into(MenuEditarSolicitante.TXT_FECHA_INGRESO_TRABAJO_ACTUAL),
        Enter.keyValues(Keys.TAB)
            .into(MenuEditarSolicitante.TXT_FECHA_INGRESO_TRABAJO_ACTUAL)
    );
  }

  private <T extends Actor> void ingresarFechaIngresoTrabajoAnterior(T actor, String fechaIngresoTrabajoAnterior) {
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_FECHA_INGRESO_TRABAJO_ANTERIOR, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(fechaIngresoTrabajoAnterior)
            .into(MenuEditarSolicitante.TXT_FECHA_INGRESO_TRABAJO_ANTERIOR),
        Enter.keyValues(Keys.TAB)
            .into(MenuEditarSolicitante.TXT_FECHA_INGRESO_TRABAJO_ANTERIOR)
    );
  }

  private <T extends Actor> void ingresarFechaFinalizacionTrabajoAnterior(T actor, String fechaFinalizacionTrabajoAnterior) {
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_FECHA_FINALIZACION_TRABAJO_ANTERIOR, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(fechaFinalizacionTrabajoAnterior)
            .into(MenuEditarSolicitante.TXT_FECHA_FINALIZACION_TRABAJO_ANTERIOR),
        Enter.keyValues(Keys.TAB)
            .into(MenuEditarSolicitante.TXT_FECHA_FINALIZACION_TRABAJO_ANTERIOR)
    );
  }

  private <T extends Actor> void ingresarTipoProfesion(T actor, String tipoProfesion) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_TIPO_PROFESION, isClickable())
            .forNoMoreThan(30).seconds());
    MenuEditarSolicitante.TXT_TIPO_PROFESION.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(tipoProfesion)
            .into(MenuEditarSolicitante.TXT_TIPO_PROFESION)
    );
    Espera.unSegundo();
    actor.attemptsTo(
        Enter.keyValues(Keys.ENTER)
            .into(MenuEditarSolicitante.TXT_TIPO_PROFESION)
    );
  }

  private <T extends Actor> void ingresarEmpleadorAnterior(T actor, String empleadorAnterior) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_EMPLEADOR_ANTERIOR, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(empleadorAnterior)
            .into(MenuEditarSolicitante.TXT_EMPLEADOR_ANTERIOR)
    );
    Espera.unSegundo();
    actor.attemptsTo(
        Enter.keyValues(Keys.ENTER)
            .into(MenuEditarSolicitante.TXT_EMPLEADOR_ANTERIOR)
    );
  }

  private <T extends Actor> void ingresarTipoOcupacion(T actor, String tipoOcupacion) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_TIPO_OCUPACION, isClickable())
            .forNoMoreThan(30).seconds());
    MenuEditarSolicitante.TXT_TIPO_OCUPACION.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(tipoOcupacion)
            .into(MenuEditarSolicitante.TXT_TIPO_OCUPACION)
    );
    Espera.unSegundo();
    actor.attemptsTo(
        Enter.keyValues(Keys.ENTER)
            .into(MenuEditarSolicitante.TXT_TIPO_OCUPACION)
    );
  }

  private <T extends Actor> void seleccionarTipoCiiu(T actor, String tipoCiiu) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_TIPO_CIIU, isClickable())
            .forNoMoreThan(30).seconds());
    MenuEditarSolicitante.TXT_TIPO_CIIU.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(tipoCiiu)
            .into(MenuEditarSolicitante.TXT_TIPO_CIIU)
    );
    Espera.unSegundo();
    actor.attemptsTo(
        Enter.keyValues(Keys.ENTER)
            .into(MenuEditarSolicitante.TXT_TIPO_CIIU)
    );


  }

  private <T extends Actor> void seleccionarTipoSectorEconomico(T actor, String tipoSectorEconomico) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_TIPO_SECTOR_ECONOMICO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.SELECTOR_TIPO_SECTOR_ECONOMICO)
    );

    switch (tipoSectorEconomico) {
      case "Financiero":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_FINANCIERO_TIPO_SECTOR_ECONOMICO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Tipo de sector económico no soportado para solicitante: " + tipoSectorEconomico
        );
    }
  }

  public static CompletarActividadEconomicaSolicitante enPagina() {
    return Tasks.instrumented(CompletarActividadEconomicaSolicitante.class);
  }
}