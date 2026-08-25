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
    String estadoCivil              = DatosSolicitante.ESTADO_CIVIL.valor().trim();
    String departamentoNacimiento   = DatosSolicitante.DEPARTAMENTO_NACIMIENTO.valor().trim();
    String ciudadNacimiento         = DatosSolicitante.CIUDAD_NACIMIENTO.valor().trim();
    String ciudadExpedicion         = DatosSolicitante.CIUDAD_EXPEDICION_DOCUMENTO.valor().trim();
    String departamentoResidencia   = DatosSolicitante.DEPARTAMENTO_RECIDENCIA.valor().trim();
    String ciudadResidencia         = DatosSolicitante.CIUDAD_RECIDENCIA.valor().trim();
    String fechaAntiguedadDomicilio = DatosSolicitante.FECHA_ANTIGUEDAD_DOMICILIO.valor().trim();
    String tipoVivienda             = DatosSolicitante.TIPO_VIVIENDA.valor().trim();
    String vereda                   = DatosSolicitante.VEREDA.valor().trim();

    seleccionarSegundoNombreYApellido(actor);
    seleccionarEstadoCivil(actor, estadoCivil);
    seleccionarDepartamentoNacimiento(actor, departamentoNacimiento);
    seleccionarCiudadNacimiento(actor, ciudadNacimiento);
    seleccionarCiudadExpedicionDocumento(actor, ciudadExpedicion);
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
    String n = normalizar(estadoCivil);
    if (n.equals("soltero") || n.equals("soltera")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_SOLTERO_ESTADO_CIVIL));
    } else {
      throw new IllegalArgumentException("Estado civil no soportado: '" + estadoCivil + "'.");
    }
  }

  private <T extends Actor> void seleccionarDepartamentoNacimiento(T actor, String depto) {
    actor.attemptsTo(Click.on(MenuEditarSolicitante.SELECTOR_DEPARTAMENTO_NACIMIENTO));
    if (normalizar(depto).equals("cundinamarca")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_CUNDINAMARCA_DEPARTAMENTO));
    } else {
      throw new IllegalArgumentException("Departamento de nacimiento no soportado: '" + depto + "'.");
    }
  }

  private <T extends Actor> void seleccionarCiudadNacimiento(T actor, String ciudad) {
    actor.attemptsTo(Click.on(MenuEditarSolicitante.SELECTOR_CIUDAD_NACIMIENTO));
    if (normalizar(ciudad).equals("chia")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_CHIA_CIUDAD));
    } else {
      throw new IllegalArgumentException("Ciudad de nacimiento no soportada: '" + ciudad + "'.");
    }
  }

  private <T extends Actor> void seleccionarCiudadExpedicionDocumento(T actor, String ciudad) {
    actor.attemptsTo(Click.on(MenuEditarSolicitante.SELECTOR_CIUDAD_EXPEDICION_DOCUMENTO));
    if (normalizar(ciudad).equals("chia")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_CHIA_CIUDAD));
    } else {
      throw new IllegalArgumentException("Ciudad de expedición no soportada: '" + ciudad + "'.");
    }
  }

  private <T extends Actor> void seleccionarDepartamentoResidencia(T actor, String depto) {
    actor.attemptsTo(Click.on(MenuEditarSolicitante.SELECTOR_DEPARTAMENTO_RESIDENCIA));
    if (normalizar(depto).equals("cundinamarca")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_CUNDINAMARCA_DEPARTAMENTO));
    } else {
      throw new IllegalArgumentException("Departamento de residencia no soportado: '" + depto + "'.");
    }
  }

  private <T extends Actor> void seleccionarCiudadResidencia(T actor, String ciudad) {
    actor.attemptsTo(Click.on(MenuEditarSolicitante.SELECTOR_CIUDAD_RESIDENCIA));
    if (normalizar(ciudad).equals("chia")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_CHIA_CIUDAD));
    } else {
      throw new IllegalArgumentException("Ciudad de residencia no soportada: '" + ciudad + "'.");
    }
  }

  private <T extends Actor> void ingresarFechaAntiguedadDomicilio(T actor, String fecha) {
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_FECHA_ANTIGUEDAD_DOMICILIO, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(fecha).into(MenuEditarSolicitante.TXT_FECHA_ANTIGUEDAD_DOMICILIO),
        Enter.keyValues(Keys.TAB).into(MenuEditarSolicitante.TXT_FECHA_ANTIGUEDAD_DOMICILIO)
    );
  }

  private <T extends Actor> void seleccionarTipoVivienda(T actor, String tipoVivienda) {
    actor.attemptsTo(Click.on(MenuEditarSolicitante.SELECTOR_TIPO_VIVIENDA));
    String n = normalizar(tipoVivienda);
    if (n.contains("propio") && n.contains("hipoteca")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_PROPIO_SIN_HIPOTECA_TIPO_VIVIENDA));
    } else {
      throw new IllegalArgumentException("Tipo de vivienda no soportado: '" + tipoVivienda + "'.");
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
    String n = normalizar(vereda);
    if (n.contains("cerca") && n.contains("piedra")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_CERCA_DE_PIEDRA_VEREDA));
    } else {
      throw new IllegalArgumentException("Vereda no soportada: '" + vereda + "'.");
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
                isVisible())
            .forNoMoreThan(30).seconds()
    );
  }

  private String normalizar(String v) {
    if (v == null) return "";
    return v.toLowerCase()
        .replace("é","e").replace("á","a").replace("ó","o")
        .replace("í","i").replace("ú","u").trim();
  }

  public static CompletarInformacionBasicaSolicitante enPagina() {
    return Tasks.instrumented(CompletarInformacionBasicaSolicitante.class);
  }
}
