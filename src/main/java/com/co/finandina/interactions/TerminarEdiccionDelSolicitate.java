package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosSolicitante;
import com.co.finandina.userinterfaces.MenuEditarSolicitante;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.utils.Espera;
import java.util.List;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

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
    String tipoReferencia = DatosSolicitante.TIPO_REFERENCIA.valor().trim();
    String nombreReferencia = DatosSolicitante.NOMBRE_REFERENCIA.valor().trim();
    String relacionFilial = DatosSolicitante.RELACION_FILIAL.valor().trim();
    String direccionReferencia = DatosSolicitante.DIRECCION_REFERENCIA.valor().trim();
    String telefonoReferencia = DatosSolicitante.TELEFONO_REFERENCIA.valor().trim();
    String ciudadReferencia = DatosSolicitante.CIUDAD_REFERENCIA.valor().trim();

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
 //   completarEstadoDeSalud(actor);
    agregarReferencias(
        actor,
        tipoReferencia,
        nombreReferencia,
        relacionFilial,
        direccionReferencia,
        telefonoReferencia,
        ciudadReferencia
    );
    actor.attemptsTo(GenerarDocumentosYValidar.enPagina());

    //Guardar
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.BTN_GUARDAR, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.BTN_GUARDAR)
    );
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_SOLICITANTE, isVisible())
            .forNoMoreThan(30).seconds()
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
        Scroll.to(PaginaCompletarInformacionSolicitud.FILA_INFORMACION_SOLICITANTE)
    );
    // Fila y botón con reintento anti-stale (Bizagi re-renderiza tras navegación)
    Espera.clickFilaTablaConReintento(actor, PaginaCompletarInformacionSolicitud.FILA_INFORMACION_SOLICITANTE);
    Espera.clickConReintento(actor, PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_SOLICITANTE);
    actor.attemptsTo(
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
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_DECLARAR_PREEXISTENCIA)
    );

    Espera.unSegundo();

    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.RADIOBUTTON_NO_EMPLEADO_BANCO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_EMPLEADO_BANCO)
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

    String normZona = tipoZonaResidencial.toLowerCase()
        .replace("á","a").replace("é","e").replace("ó","o")
        .replace("í","i").replace("ú","u").trim();
    if (normZona.equals("rural")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_RURAL_ZONA_RECIDENCIAL));
    } else {
      throw new IllegalArgumentException(
          "Tipo de zona residencial no soportado: '" + tipoZonaResidencial + "'. Aceptado: 'Rural'.");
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

    if ("2".equals(estratoVivienda.trim())) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_2_ESTRACTO_VIVIENDA));
    } else {
      throw new IllegalArgumentException(
          "Estrato de vivienda no soportado: '" + estratoVivienda + "'. Actualmente solo se soporta '2'.");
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

    String normContr = tipoContribuyente.toLowerCase()
        .replace("á","a").replace("é","e").replace("ó","o")
        .replace("í","i").replace("ú","u").trim();
    if (normContr.contains("regimen") || normContr.contains("comun")) {
      actor.attemptsTo(Click.on(MenuEditarSolicitante.OPCION_REGIMEN_COMUN_TIPO_CONTRIBUYENTE));
    } else {
      throw new IllegalArgumentException(
          "Tipo de contribuyente no soportado: '" + tipoContribuyente + "'.");
    }
  }

  private <T extends Actor> void responderNoListaChequeo(T actor) {
    List<WebElementFacade> radiosNo = MenuEditarSolicitante.RADIOBUTTON_NO_PREGUNTAS_LISTA_CHEQUEO
        .resolveAllFor(actor);

    int cantidad = radiosNo.size();

    if (cantidad == 0) {
      throw new IllegalStateException(
          "No se encontraron opciones 'No' para responder la lista de chequeo."
      );
    }

    for (WebElementFacade radioNo : radiosNo) {
      if (radioNo.isVisible() && radioNo.isClickable()) {
        radioNo.click();
      }
    }
  }

  private <T extends Actor> void completarEstadoDeSalud(T actor) {
    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.ENCABEZADO_CATEGORIA_ESTADO_DE_SALUD_EDITAR_SOLICITANTE),
        WaitUntil.the(MenuEditarSolicitante.RADIOBUTTON_NO_DECLARACION_ENFERMEDAD_DIFERENTE, isVisible())
            .forNoMoreThan(30).seconds()
    );

    responderNoListaChequeo(actor);

    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_DECLARACION_ENFERMEDAD_DIFERENTE)
    );

    ingresarPeso(actor, "65");
    ingresarEstatura(actor, "170");

    actor.attemptsTo(
        Click.on(MenuEditarSolicitante.RADIOBUTTON_NO_PRACTICAS_ALGUN_DEPORTE)
    );

    seleccionarSeguroVida(actor);
  }

  private <T extends Actor> void ingresarPeso(T actor, String peso) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_PESO, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarSolicitante.TXT_PESO.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(peso)
            .into(MenuEditarSolicitante.TXT_PESO)
    );
  }

  private <T extends Actor> void ingresarEstatura(T actor, String estatura) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_ESTATURA, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarSolicitante.TXT_ESTATURA.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(estatura)
            .into(MenuEditarSolicitante.TXT_ESTATURA)
    );
  }

  private <T extends Actor> void seleccionarSeguroVida(T actor) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_SEGURO_VIDA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarSolicitante.SELECTOR_SEGURO_VIDA),
        Click.on(MenuEditarSolicitante.OPCION_LOS_DE_LEY_SEGURO_VIDA)
    );
  }

  private <T extends Actor> void agregarReferencias(
      T actor,
      String tipoReferencia,
      String nombreReferencia,
      String relacionFilial,
      String direccionReferencia,
      String telefonoReferencia,
      String ciudadReferencia
  ) {
    Espera.clickConReintento(actor,
        MenuEditarSolicitante.ENCABEZADO_CATEGORIA_RELACION_PATRIMONIAL_Y_REFERENCIAS_EDITAR_SOLICITANTE);
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.BTN_ADICIONAR_REFERENCIAS, isClickable())
            .forNoMoreThan(30).seconds()
    );

    agregarUnaReferencia(
        actor,
        tipoReferencia,
        nombreReferencia,
        relacionFilial,
        direccionReferencia,
        telefonoReferencia,
        ciudadReferencia
    );

    agregarUnaReferencia(
        actor,
        tipoReferencia,
        nombreReferencia,
        relacionFilial,
        direccionReferencia,
        telefonoReferencia,
        ciudadReferencia
    );
  }

  private <T extends Actor> void agregarUnaReferencia(
      T actor,
      String tipoReferencia,
      String nombreReferencia,
      String relacionFilial,
      String direccionReferencia,
      String telefonoReferencia,
      String ciudadReferencia
  ) {
    // Esperar y hacer clic con reintento — Bizagi re-renderiza la lista tras cada guardado
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.BTN_ADICIONAR_REFERENCIAS, isClickable())
            .forNoMoreThan(30).seconds()
    );
    Espera.clickConReintento(actor, MenuEditarSolicitante.BTN_ADICIONAR_REFERENCIAS);

    // Esperar explícitamente a que el formulario de referencia sea visible antes de llenarlo
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_TIPO_REFERENCIA, isClickable())
            .forNoMoreThan(30).seconds()
    );

    seleccionarTipoReferencia(actor, tipoReferencia);
    ingresarNombreReferencia(actor, nombreReferencia);
    seleccionarRelacionFilial(actor, relacionFilial);
    ingresarDireccionReferencia(actor, direccionReferencia);
    ingresarTelefonoReferencia(actor, telefonoReferencia);
    ingresarCiudadReferencia(actor, ciudadReferencia);

    // Guardar con reintento y esperar que el DOM se estabilice antes de la próxima referencia
    Espera.clickConReintento(actor, MenuEditarSolicitante.BTN_GUARDAR_REFERENCIA);
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.BTN_ADICIONAR_REFERENCIAS, isClickable())
            .forNoMoreThan(30).seconds()
    );
    // Pausa para que Bizagi termine el re-render del listado de referencias
    Espera.tresSegundos();
  }

  private <T extends Actor> void seleccionarTipoReferencia(T actor, String tipoReferencia) {
    // El selector ya debe estar visible (garantizado por el WaitUntil en agregarUnaReferencia)
    Espera.clickConReintento(actor, MenuEditarSolicitante.SELECTOR_TIPO_REFERENCIA);

    String norm = tipoReferencia.toLowerCase()
        .replace("é","e").replace("á","a").replace("ó","o")
        .replace("í","i").replace("ú","u").trim();
    if (norm.contains("personal")) {
      Espera.clickConReintento(actor, MenuEditarSolicitante.OPCION_REFERENCIA_PERSONAL_TIPO_REFERENCIA);
    } else {
      throw new IllegalArgumentException(
          "Tipo de referencia no soportado: '" + tipoReferencia + "'. Aceptado: 'Referencia Personal'."
      );
    }
  }

  private <T extends Actor> void ingresarNombreReferencia(T actor, String nombreReferencia) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_NOMBRE_REFERENCIA, isClickable())
            .forNoMoreThan(30).seconds()
    );
    // Re-resolver antes de clear para evitar stale tras abrir el formulario
    for (int i = 0; i < 3; i++) {
      try {
        MenuEditarSolicitante.TXT_NOMBRE_REFERENCIA.resolveFor(actor).clear();
        break;
      } catch (org.openqa.selenium.StaleElementReferenceException e) {
        if (i == 2) throw e;
        try { Thread.sleep(500); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
      }
    }
    actor.attemptsTo(
        Enter.theValue(nombreReferencia)
            .into(MenuEditarSolicitante.TXT_NOMBRE_REFERENCIA)
    );
  }

  private <T extends Actor> void seleccionarRelacionFilial(T actor, String relacionFilial) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.SELECTOR_RELACION_FILIAL, isClickable())
            .forNoMoreThan(30).seconds()
    );
    Espera.clickConReintento(actor, MenuEditarSolicitante.SELECTOR_RELACION_FILIAL);

    String norm = relacionFilial.toLowerCase()
        .replace("é","e").replace("á","a").replace("ó","o")
        .replace("í","i").replace("ú","u").trim();
    if (norm.contains("tio") || norm.contains("tía") || norm.contains("tia")) {
      Espera.clickConReintento(actor, MenuEditarSolicitante.OPCION_TIO_RELACION_FILIAL);
    } else {
      throw new IllegalArgumentException(
          "Relación filial no soportada: '" + relacionFilial + "'. Aceptada: 'Tío/a'."
      );
    }
  }

  private <T extends Actor> void ingresarDireccionReferencia(T actor, String direccionReferencia) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_DIRECCION_REFERENCIA, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarSolicitante.TXT_DIRECCION_REFERENCIA.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(direccionReferencia)
            .into(MenuEditarSolicitante.TXT_DIRECCION_REFERENCIA)
    );
  }

  private <T extends Actor> void ingresarTelefonoReferencia(T actor, String telefonoReferencia) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_TELEFONO_REFERENCIA, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarSolicitante.TXT_TELEFONO_REFERENCIA.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(telefonoReferencia)
            .into(MenuEditarSolicitante.TXT_TELEFONO_REFERENCIA)
    );
  }

  private <T extends Actor> void ingresarCiudadReferencia(T actor, String ciudadReferencia) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarSolicitante.TXT_CIUDAD_REFERENCIA, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarSolicitante.TXT_CIUDAD_REFERENCIA.resolveFor(actor).clear();
    actor.attemptsTo(
        Enter.theValue(ciudadReferencia)
            .into(MenuEditarSolicitante.TXT_CIUDAD_REFERENCIA)
    );

    Espera.unSegundo();

    actor.attemptsTo(
        Enter.keyValues(Keys.ENTER)
            .into(MenuEditarSolicitante.TXT_CIUDAD_REFERENCIA)
    );
  }

  public static TerminarEdiccionDelSolicitate enPagina() {
    return Tasks.instrumented(TerminarEdiccionDelSolicitate.class);
  }
}