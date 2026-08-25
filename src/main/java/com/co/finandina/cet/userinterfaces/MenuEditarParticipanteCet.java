package com.co.finandina.cet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Localizadores del modal "Adicionar / Editar Participantes" — flujo CET (FinanFast - Vehículo CET).
 *
 * IMPORTANTE: todos los campos del modal se localizan por su atributo {@code data-render-xpath},
 * que es ESTABLE y semántico (a diferencia de los ids 'combo-{guid}' que cambian entre renders).
 * Estos XPaths fueron extraídos directamente del DOM real de Bizagi inspeccionando el modal en vivo
 * para el caso CET (cédula 1007771954).
 *
 * Tipos de control en este modal:
 *  - text/date  : {@code [data-render-xpath='...'] //input}                 (set value + eventos)
 *  - autocomplete (idP_*) : input.ui-autocomplete-input → escribir y elegir li de ul.ui-autocomplete
 *  - combo (dropdown) : input[id^='combo-'] → abrir listbox-{guid} y elegir li por texto
 *  - radio boolean : label[for$='yes'] / label[for$='no']  ("Si"/"No")
 */
public class MenuEditarParticipanteCet {

  private MenuEditarParticipanteCet() {}

  // ── Botón "+" para adicionar participante (en la tabla de Participantes) ──────
  public static final Target BTN_ADICIONAR_PARTICIPANTE = Target.the("Botón Adicionar Participantes")
      .locatedBy("//li[@title='Adicionar Participantes'][@data-action='add']"
          + " | //li[@data-action='add'][@alt='Adicionar Participantes']"
          + " | //li[@title='Adicionar Participantes']");

  // ── Modal ────────────────────────────────────────────────────────────────────
  public static final Target MODAL = Target.the("Modal Adicionar/Editar Participantes")
      .locatedBy("//div[contains(@class,'ui-dialog')]"
          + "[.//span[contains(@class,'ui-dialog-title')][contains(.,'Participantes')]]");

  public static final Target BTN_MAXIMIZAR_MODAL = Target.the("Botón maximizar modal")
      .locatedBy("//div[contains(@class,'ui-dialog')]//*[contains(@class,'ui-dialog-titlebar-maximize')]");

  // ── Información Búsqueda ──────────────────────────────────────────────────────
  public static final Target COMBO_TIPO_ID_BUSQUEDA = Target.the("Combo Tipo Identificación Búsqueda")
      .locatedBy("//div[@data-render-xpath='idP_TipoIdentificaBusqueda']//input[starts-with(@id,'combo-')]");

  public static final Target TXT_NUMERO_BUSQUEDA = Target.the("Campo Número Identificación Búsqueda")
      .locatedBy("//div[@data-render-xpath='sNumeroIdentificaciBusque']//input");

  public static final Target BTN_BUSCAR_CLIENTE = Target.the("Botón Buscar Cliente")
      .locatedBy("//input[@value='Buscar Cliente'] | //button[normalize-space()='Buscar Cliente']");

  // ── Tipo Participante (Información General) ───────────────────────────────────
  public static final Target COMBO_TIPO_PARTICIPANTE = Target.the("Combo Tipo Participante")
      .locatedBy("//div[@data-render-xpath='idP_TipoParticipante']//input[starts-with(@id,'combo-')]");

  // ── Pestañas ──────────────────────────────────────────────────────────────────
  public static final Target TAB_PERSONA_NATURAL = Target.the("Pestaña Persona Natural")
      .locatedBy("//a[contains(@class,'ui-tabs-anchor')][normalize-space()='Persona Natural']");

  public static final Target TAB_MONEDA_PEP_FATCA = Target.the("Pestaña Moneda Extranjera / PEP's / FATCA")
      .locatedBy("//a[contains(@class,'ui-tabs-anchor')][contains(.,'Moneda Extranjera')]");

  // ── Soporte consulta riesgos (carga de archivo) ──────────────────────────────
  // ojo: en el DOM el render-xpath está escrito 'riegos' (sin la 's')
  public static final Target FILE_SOPORTE_CONSULTA_RIESGOS = Target.the("Input file Soporte consulta riesgos")
      .locatedBy("//div[@data-render-xpath='idM_PersonaNatural.fSoporteconsultariegos']//input[@type='file']");

  public static final Target LINK_ADJUNTAR_SOPORTE = Target.the("Link adjuntar Soporte consulta riesgos")
      .locatedBy("//div[@data-render-xpath='idM_PersonaNatural.fSoporteconsultariegos']//a");

  // ── Botones del modal ─────────────────────────────────────────────────────────
  public static final Target BTN_GUARDAR = Target.the("Botón Guardar participante")
      .locatedBy("//div[contains(@class,'ui-dialog')]"
          + "[.//span[contains(@class,'ui-dialog-title')][contains(.,'Participantes')]]"
          + "//button[normalize-space()='Guardar']");

  public static final Target BTN_CANCELAR = Target.the("Botón Cancelar participante")
      .locatedBy("//div[contains(@class,'ui-dialog')]"
          + "[.//span[contains(@class,'ui-dialog-title')][contains(.,'Participantes')]]"
          + "//button[normalize-space()='Cancelar']");
}
