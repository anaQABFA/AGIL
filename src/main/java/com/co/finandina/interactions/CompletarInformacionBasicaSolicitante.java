package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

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

public class CompletarInformacionBasicaSolicitante implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    String estadoCivil = DatosSolicitante.ESTADO_CIVIL.valor().trim();
    String departamentoNacimiento = DatosSolicitante.DEPARTAMENTO_NACIMIENTO.valor().trim();
    String ciudadNacimiento = DatosSolicitante.CIUDAD_NACIMIENTO.valor().trim();
    String ciudadExpedicionDocumento = DatosSolicitante.CIUDAD_EXPEDICION_DOCUMENTO.valor().trim();
    String departamentoResidencia = DatosSolicitante.DEPARTAMENTO_RECIDENCIA.valor().trim();
    String ciudadResidencia = DatosSolicitante.CIUDAD_RECIDENCIA.valor().trim();
    String fechaAntiguedadDomicilio = DatosSolicitante.FECHA_ANTIGUEDAD_DOMICILIO.valor().trim();
    String tipoVivienda = DatosSolicitante.TIPO_VIVIENDA.valor().trim();
    String vereda = DatosSolicitante.VEREDA.valor().trim();

    seleccionarSegundoNombreYApellido(actor);
    seleccionarEstadoCivil(actor, estadoCivil);
    seleccionarDepartamentoNacimiento(actor, departamentoNacimiento);
    seleccionarCiudadNacimiento(actor, ciudadNacimiento);
    seleccionarCiudadExpedicionDocumento(actor, ciudadExpedicionDocumento);
    seleccionarDepartamentoResidencia(actor, departamentoResidencia);
    seleccionarCiudadResidencia(actor, ciudadResidencia);
    ingresarFechaAntiguedadDomicilio(actor, fechaAntiguedadDomicilio);
    seleccionarTipoVivienda(actor, tipoVivienda);
    crearDireccionRural(actor, vereda);
    validarCategoriasVisibles(actor);
  }

  private <T extends Actor> void seleccionarSegundoNombreYApellido(T actor) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_SEGUNDO_NOMBRE),
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_SEGUNDO_APELLIDO)
    );
  }

  private <T extends Actor> void seleccionarEstadoCivil(T actor, String estadoCivil) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_ESTADO_CIVIL, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.SELECTOR_ESTADO_CIVIL)
    );

    switch (estadoCivil) {
      case "Soltero":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_SOLTERO_ESTADO_CIVIL)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Estado civil no soportado para solicitante: " + estadoCivil
        );
    }
  }

  private <T extends Actor> void seleccionarDepartamentoNacimiento(T actor, String departamentoNacimiento) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.SELECTOR_DEPARTAMENTO_NACIMIENTO)
    );

    switch (departamentoNacimiento) {
      case "Cundinamarca":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_CUNDINAMARCA_DEPARTAMENTO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Departamento de nacimiento no soportado para solicitante: " + departamentoNacimiento
        );
    }
  }

  private <T extends Actor> void seleccionarCiudadNacimiento(T actor, String ciudadNacimiento) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.SELECTOR_CIUDAD_NACIMIENTO)
    );

    switch (ciudadNacimiento) {
      case "CHIA":
      case "Chia":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_CHIA_CIUDAD)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Ciudad de nacimiento no soportada para solicitante: " + ciudadNacimiento
        );
    }
  }

  private <T extends Actor> void seleccionarCiudadExpedicionDocumento(T actor, String ciudadExpedicionDocumento) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.SELECTOR_CIUDAD_EXPEDICION_DOCUMENTO)
    );

    switch (ciudadExpedicionDocumento) {
      case "CHIA":
      case "Chia":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_CHIA_CIUDAD)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Ciudad de expedición del documento no soportada para solicitante: " + ciudadExpedicionDocumento
        );
    }
  }

  private <T extends Actor> void seleccionarDepartamentoResidencia(T actor, String departamentoResidencia) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.SELECTOR_DEPARTAMENTO_RESIDENCIA)
    );

    switch (departamentoResidencia) {
      case "Cundinamarca":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_CUNDINAMARCA_DEPARTAMENTO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Departamento de residencia no soportado para solicitante: " + departamentoResidencia
        );
    }
  }

  private <T extends Actor> void seleccionarCiudadResidencia(T actor, String ciudadResidencia) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.SELECTOR_CIUDAD_RESIDENCIA)
    );

    switch (ciudadResidencia) {
      case "CHIA":
      case "Chia":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_CHIA_CIUDAD)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Ciudad de residencia no soportada para solicitante: " + ciudadResidencia
        );
    }
  }

  private <T extends Actor> void ingresarFechaAntiguedadDomicilio(T actor, String fechaAntiguedadDomicilio) {
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_FECHA_ANTIGUEDAD_DOMICILIO, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(fechaAntiguedadDomicilio)
            .into(MenuEditarSolicitante.TXT_FECHA_ANTIGUEDAD_DOMICILIO),
        Enter.keyValues(Keys.TAB)
            .into(MenuEditarSolicitante.TXT_FECHA_ANTIGUEDAD_DOMICILIO)
    );
  }

  private <T extends Actor> void seleccionarTipoVivienda(T actor, String tipoVivienda) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.SELECTOR_TIPO_VIVIENDA)
    );

    switch (tipoVivienda) {
      case "Propio sin Hipoteca":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_PROPIO_SIN_HIPOTECA_TIPO_VIVIENDA)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Tipo de vivienda no soportado para solicitante: " + tipoVivienda
        );
    }
  }

  private <T extends Actor> void crearDireccionRural(T actor, String vereda) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.BTN_CREAR_DIRECCIONES),
        WaitUntil.the(MenuEditarSolicitante.ENCABEZADO_CREAR_DIRECCIONES, isVisible())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.BTN_DIRECCION_RURAL),
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_VEREDA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.SELECTOR_VEREDA)
    );

    switch (vereda) {
      case "CERCA DE PIEDRA":
      case "Cerca de Piedra":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_CERCA_DE_PIEDRA_VEREDA)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Vereda no soportada para solicitante: " + vereda
        );
    }

    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.BTN_CREAR_DIRECCION_RESIDENCIAL),
        WaitUntil.the(MenuEditarSolicitante.BTN_CREAR_DIRECCION_OFICINA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.BTN_CREAR_DIRECCION_OFICINA),
        Click.on(MenuEditarSolicitante.BTN_GUARDAR_DIRECCIONES)
    );
  }

  private <T extends Actor> void validarCategoriasVisibles(T actor) {
    actor.attemptsTo(
        WaitUntil.the(
                MenuEditarSolicitante.ENCABEZADO_CATEGORIA_INFORMACION_BASICA_EDITAR_SOLICITANTE,
                isVisible()
            )
            .forNoMoreThan(30).seconds()
    );
  }

  public static CompletarInformacionBasicaSolicitante enPagina() {
    return Tasks.instrumented(CompletarInformacionBasicaSolicitante.class);
  }
}