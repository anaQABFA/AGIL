package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosSolicitante;
import com.co.finandina.userinterfaces.MenuEditarSolicitante;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class TerminarEdiccionDelSolicitate implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {

    String tipoZonaResidencial = DatosSolicitante.TIPO_ZONA_RECIDENCIAL.valor().trim();
    String telefonoResidencia = DatosSolicitante.TELEFONO_RECIDENCIA.valor().trim();
    String barrio = DatosSolicitante.BARRIO.valor().trim();
    String estratoVivienda = DatosSolicitante.ESTRACTO_VIVIENDA.valor().trim();
    String ciudadDondeTrabaja = DatosSolicitante.CIUDAD_DONDE_TRABAJA.valor().trim();
    String telefonoOficina = DatosSolicitante.TELEFONO_OFICINA.valor().trim();
    String tipoContribuyente = DatosSolicitante.TIPO_CONTRIBUYENTE.valor().trim();

    validarTrazabilidadOCompletarInformacionAdicional(actor);
    editarSolicitante(actor);
    completarInformacionBasicaAdicional(actor);
    completarInformacionDeContacto(
        actor,
        tipoZonaResidencial,
        telefonoResidencia,
        barrio,
        estratoVivienda,
        ciudadDondeTrabaja,
        telefonoOficina,
        tipoContribuyente
    );
  }

  private <T extends Actor> void validarTrazabilidadOCompletarInformacionAdicional(T actor) {
    boolean trazabilidadVisible = PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD
        .resolveAllFor(actor)
        .stream()
        .anyMatch(elemento -> elemento.isVisible());

    if (!trazabilidadVisible) {
      actor.attemptsTo(
          IrACompletarInformacionBandejaEntrada.completarInformacionAdicional()
      );
    }

    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD, isVisible())
            .forNoMoreThan(30).seconds()
    );
  }

  private <T extends Actor> void editarSolicitante(T actor) {
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_SOLICITANTE, isVisible())
            .forNoMoreThan(30).seconds(),
        Scroll.to(PaginaCompletarInformacionSolicitud.FILA_INFORMACION_SOLICITANTE),
        Click.on(PaginaCompletarInformacionSolicitud.FILA_INFORMACION_SOLICITANTE),
        Click.on(PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_SOLICITANTE),
        WaitUntil.the(MenuEditarSolicitante.ENCABEZADO_EDITAR_SOLICITANTES, isVisible())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.BTN_MAXIMIZAR_MENU_EDITAR_SOLICITANTE),
        WaitUntil.the(
                MenuEditarSolicitante.ENCABEZADO_CATEGORIA_INFORMACION_BASICA_EDITAR_SOLICITANTE,
                isVisible()
            )
            .forNoMoreThan(30).seconds()
    );
  }

  private <T extends Actor> void completarInformacionBasicaAdicional(T actor) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.RADIBUTTON_NO_DECLARAR_PREEXISTENCIA)
    );

    Espera.unSegundo();

    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.RADIBUTTON_NO_EMPLEADO_BANCO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.RADIBUTTON_NO_EMPLEADO_BANCO)
    );
  }

  private <T extends Actor> void completarInformacionDeContacto(
      T actor,
      String tipoZonaResidencial,
      String telefonoResidencia,
      String barrio,
      String estratoVivienda,
      String ciudadDondeTrabaja,
      String telefonoOficina,
      String tipoContribuyente
  ) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.ENCABEZADO_CATEGORIA_INFORMACION_DE_CONTACTO_EDITAR_SOLICITANTE),
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_ZONA_RECIDENCIAL, isVisible())
            .forNoMoreThan(30).seconds()
    );

    seleccionarZonaResidencial(actor, tipoZonaResidencial);
    ingresarTelefonoResidencia(actor, telefonoResidencia);
    ingresarBarrio(actor, barrio);
    seleccionarEstratoVivienda(actor, estratoVivienda);
    seleccionarCiudadDondeTrabaja(actor, ciudadDondeTrabaja);
    ingresarTelefonoOficina(actor, telefonoOficina);
    seleccionarTipoContribuyente(actor, tipoContribuyente);
  }

  private <T extends Actor> void seleccionarZonaResidencial(T actor, String tipoZonaResidencial) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_ZONA_RECIDENCIAL, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.SELECTOR_ZONA_RECIDENCIAL)
    );

    switch (tipoZonaResidencial) {
      case "Rural":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_RURAL_ZONA_RECIDENCIAL)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Tipo de zona residencial no soportado para solicitante: " + tipoZonaResidencial
        );
    }
  }

  private <T extends Actor> void ingresarTelefonoResidencia(T actor, String telefonoResidencia) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_TELEFONO_RECIDENCIA, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarSolicitante.TXT_TELEFONO_RECIDENCIA.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(telefonoResidencia)
            .into(MenuEditarSolicitante.TXT_TELEFONO_RECIDENCIA)
    );
  }

  private <T extends Actor> void ingresarBarrio(T actor, String barrio) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_BARRIO, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarSolicitante.TXT_BARRIO.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(barrio)
            .into(MenuEditarSolicitante.TXT_BARRIO)
    );
  }

  private <T extends Actor> void seleccionarEstratoVivienda(T actor, String estratoVivienda) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_ESTRACTO_VIVIENDA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.SELECTOR_ESTRACTO_VIVIENDA)
    );

    switch (estratoVivienda) {
      case "2":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_2_ESTRACTO_VIVIENDA)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Estrato de vivienda no soportado para solicitante: " + estratoVivienda
        );
    }
  }

  private <T extends Actor> void seleccionarCiudadDondeTrabaja(T actor, String ciudadDondeTrabaja) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_CIUDAD_DONDE_TRABAJA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.SELECTOR_CIUDAD_DONDE_TRABAJA)
    );

    switch (ciudadDondeTrabaja) {
      case "CHIA":
      case "Chia":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_CHIA_CIUDAD_DONDE_TRABAJA)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Ciudad donde trabaja no soportada para solicitante: " + ciudadDondeTrabaja
        );
    }
  }

  private <T extends Actor> void ingresarTelefonoOficina(T actor, String telefonoOficina) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_TELEFONO_OFICINA, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarSolicitante.TXT_TELEFONO_OFICINA.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(telefonoOficina)
            .into(MenuEditarSolicitante.TXT_TELEFONO_OFICINA)
    );
  }

  private <T extends Actor> void seleccionarTipoContribuyente(T actor, String tipoContribuyente) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_TIPO_CONTRIBUYENTE, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.SELECTOR_TIPO_CONTRIBUYENTE)
    );

    switch (tipoContribuyente) {
      case "Regimen Comun":
      case "Régimen Común":
        actor.attemptsTo(
            Click.on(MenuEditarSolicitante.OPCION_REGIMEN_COMUN_TIPO_CONTRIBUYENTE)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Tipo contribuyente no soportado para solicitante: " + tipoContribuyente
        );
    }
  }

  public static TerminarEdiccionDelSolicitate enPagina() {
    return Tasks.instrumented(TerminarEdiccionDelSolicitate.class);
  }
}