package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaAdminCasos {

  // ── Menú Admin ────────────────────────────────────────────────────────────────
  // ID estable confirmado en DOM real
  public static final Target MENU_ADMIN_BTN = Target.the("Botón menú Admin")
      .locatedBy("//*[@id='menuListAdmin']");

  // Administración de procesos es ul[1] dentro de #categories — confirmado
  public static final Target OPCION_ADMINISTRACION_PROCESOS = Target.the(
      "Opción Administración de procesos")
      .locatedBy("//*[@id='categories']/ul[1]");

  // Casos es ul[3] dentro de #categories — confirmado
  public static final Target OPCION_CASOS = Target.the("Opción Casos")
      .locatedBy("//*[@id='categories']/ul[3]");

  // ── Modal Casos — campo número de caso ──────────────────────────────────────
  // ID confirmado en DOM: #caseInput (estable, semántico)
  public static final Target TXT_NUMERO_CASO = Target.the("Campo número de caso")
      .locatedBy("//*[@id='caseInput']");

  // ID confirmado: #btn-admin-case-search
  public static final Target BTN_BUSCAR_CASO = Target.the("Botón Buscar casos")
      .locatedBy("//*[@id='btn-admin-case-search']");

  // ── Tabla resultados: checkbox de la fila con Analizar Solicitud ─────────────
  // Confirmado en DOM real: hay DOS checkboxes en la fila de "Analizar Solicitud":
  //   1. name="CaseAdmin"      → checkbox del caso (columna 1) — NO este
  //   2. name="workItemAdmin"  → checkbox de la ACTIVIDAD — ESTE es el correcto
  // El valor del workItemAdmin contiene "Analizar Solicitud" en formato:
  //   idCaso|idWorkItem|NombreActividad|numeroCaso
  public static final Target CHECKBOX_FILA_ANALIZAR_SOLICITUD = Target.the(
      "Checkbox de la actividad Analizar Solicitud (workItemAdmin)")
      .locatedBy(
          "//*[@id='dinamicContent']//input[@name='workItemAdmin']"
          + "[contains(@value,'Analizar Solicitud')]"
      );

  // Enlace "Analizar Solicitud" — clase estable 'activityClicked', texto estable
  public static final Target LINK_ANALIZAR_SOLICITUD_MODAL = Target.the(
      "Enlace Analizar Solicitud en tabla de resultados del modal")
      .locatedBy(
          "//*[@id='dinamicContent']//a[normalize-space()='Analizar Solicitud']"
          + " | //*[@id='dinamicContent']//a[@class='activityClicked'][normalize-space()='Analizar Solicitud']"
      );

  // ── Botón Reasignar — ID confirmado ──────────────────────────────────────────
  public static final Target BTN_REASIGNAR = Target.the("Botón Reasignar")
      .locatedBy("//*[@id='btn-admin-case-reassign']");

  // ── Buscar usuario ────────────────────────────────────────────────────────────
  // ID confirmado: #userNameInput (estable)
  public static final Target TXT_NOMBRE_USUARIO = Target.the("Campo nombre usuario")
      .locatedBy("//*[@id='userNameReassignInput']");  // ID confirmado en DOM real

  // ID confirmado: #btn-users-table-search
  public static final Target BTN_BUSCAR_USUARIO = Target.the("Botón Buscar usuario")
      .locatedBy("//*[@id='btn-users-table-search']");

  // Confirmado en DOM: es un <button class="bizagi-wp-userstable-userlink">
  // El ID del botón es dinámico (ID del usuario) — usar la clase estable
  public static final Target LINK_REASIGNAR_RESULTADO_USUARIO = Target.the(
      "Botón Reasignar del usuario encontrado")
      .locatedBy("//button[contains(@class,'bizagi-wp-userstable-userlink')]");

  // ── Cerrar modal — clase confirmada: 'ui-dialog-titlebar-close' ───────────────
  public static final Target BTN_CERRAR_MODAL = Target.the("Botón X cerrar modal")
      .locatedBy("//a[contains(@class,'ui-dialog-titlebar-close')]");

  // ── Buscador de la bandeja — ID confirmado: #menuQuery ────────────────────────
  // (El buscador de la barra superior usa #menuQuery, no #ui-bizagi-wp-app-search)
  public static final Target TXT_BUSCAR_CASO_BANDEJA = Target.the(
      "Campo buscar en la barra superior")
      .locatedBy("//*[@id='menuQuery']");

  // ── Tabla de la bandeja — ID confirmado ───────────────────────────────────────
  public static final Target TABLA_BANDEJA_TBODY = Target.the("Tabla bandeja tbody")
      .locatedBy("//*[@id='ui-bizagi-wp-app-inbox-grid-cases']/tbody");

  // "Analizar Solicitud" en la bandeja — clase 'activityClicked' + texto
  public static final Target LINK_ANALIZAR_SOLICITUD = Target.the(
      "Enlace Analizar Solicitud en la bandeja de entrada")
      .locatedBy(
          "//*[@id='ui-bizagi-wp-app-inbox-grid-cases']//a[normalize-space()='Analizar Solicitud']"
          + " | //*[@id='ui-bizagi-wp-app-inbox-grid-cases']/tbody/tr/td"
          + "//a[normalize-space()='Analizar Solicitud']"
      );

  // ── Paginación bandeja ────────────────────────────────────────────────────────
  public static Target paginaNumero(int pagina) {
    return Target.the("Página " + pagina + " en paginación")
        .locatedBy(
            "//*[@id='casesPagination']//a[normalize-space()='" + pagina + "']"
        );
  }
}
