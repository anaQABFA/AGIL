package com.co.finandina.cet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Localizadores para la navegación del menú Nuevo Caso → FinanFast → Vehículo CET.
 */
public class PaginaNuevoCasoFinanFast {

  // ── Menú principal ───────────────────────────────────────────────────────────

  /**
   * Ítem "FinanFast" en el dropdown de Nuevo Caso.
   * Nivel: Nuevo Caso → FinanFast
   */
  public static final Target MENU_FINANFAST = Target.the("Submenú FinanFast")
      .locatedBy("//li[contains(@class,'category')][.//h3[normalize-space()='FinanFast']]"
          + " | //*[@id='allProcesses']//h3[normalize-space()='FinanFast']"
          + " | //h3[normalize-space()='FinanFast']");

  /**
   * Ítem "Vehículo CET" dentro del submenú FinanFast.
   * Nivel: Nuevo Caso → FinanFast → Vehículo CET
   */
  public static final Target MENU_VEHICULO_CET = Target.the("Submenú Vehículo CET")
      .locatedBy("//*[@id='allProcesses']/ul[2]/li"
          + " | //li[contains(@class,'category')][.//h3[normalize-space()='Vehiculo CET']]"
          + " | //li[@biz-autotest='newcase__category__4']"
          + " | //h3[normalize-space()='Vehiculo CET']");

  /**
   * Opción final "Solicitud Crédito de Vehículo CET".
   * Nivel: Nuevo Caso → FinanFast → Vehículo CET → Solicitud Crédito de Vehículo CET
   */
  public static final Target MENU_SOLICITUD_CREDITO_VEHICULO_CET = Target.the(
      "Opción Solicitud Crédito de Vehículo CET")
      .locatedBy("//*[@id='allProcesses']/ul/li"
          + " | //li[@biz-autotest='newcase__process__110']"
          + " | //li[contains(@class,'process')]//span[contains(normalize-space(),'Solicitud') and contains(normalize-space(),'Vehiculo CET')]"
          + " | //li[contains(@class,'process')]//span[contains(normalize-space(),'Solicitud Cr') and contains(normalize-space(),'Vehiculo CET')]");

  // ── Primera pantalla: Registrar Solicitud ────────────────────────────────────

  /** Encabezado de la primera pantalla del proceso CET. */
  public static final Target ENCABEZADO_REGISTRAR_SOLICITUD = Target.the(
      "Encabezado Registrar Solicitud CET")
      .locatedBy("//div[contains(@class,'breadcrumb') or contains(@class,'title')]"
          + "[contains(normalize-space(),'Registrar Solicitud')]"
          + " | //*[normalize-space()='Perfilamiento de Vehículo CET › Registrar Solicitud']"
          + " | //li[normalize-space()='Registrar Solicitud']");

  /** Tab "Información Solicitud" */
  public static final Target TAB_INFORMACION_SOLICITUD = Target.the("Tab Información Solicitud")
      .locatedBy("//a[normalize-space()='Información Solicitud']"
          + " | //li[@aria-controls][normalize-space()='Información Solicitud']");

  /** Tab "Solicitudes en Curso" */
  public static final Target TAB_SOLICITUDES_EN_CURSO = Target.the("Tab Solicitudes en Curso")
      .locatedBy("//a[normalize-space()='Solicitudes en Curso']"
          + " | //li[@aria-controls][normalize-space()='Solicitudes en Curso']");

  // ── Sección ¿Tienes Código Aliado Referido? ─────────────────────────────────

  public static final Target RADIOBUTTON_NO_CODIGO_ALIADO = Target.the(
      "Radiobutton No para ¿Tienes Código Aliado Referido?")
      .locatedBy("//div[contains(@data-render-xpath,'CodigoAliadoReferido') or contains(@data-render-xpath,'AliaoReferido')]"
          + "//label[normalize-space()='No']"
          + " | //label[normalize-space()='No'][preceding::*[contains(normalize-space(),'Código Aliado Referido')][1]]");

  // ── Sección Fuente y Origen del negocio ─────────────────────────────────────

  public static final Target SELECTOR_FUENTE_NEGOCIO = Target.the("Selector Fuente del negocio")
      .locatedBy("//input[@id='combo-8e761c0c-f665-4954-84ae-b67d798865d7']");

  public static final Target OPCION_MERCADO_NATURAL_FUENTE = Target.the(
      "Opción Mercado Natural en Fuente del negocio")
      .locatedBy("//li[@id='opt-12'][normalize-space()='Mercado Natural']"
          + " | //ul[@id='listbox-8e761c0c-f665-4954-84ae-b67d798865d7']//li[normalize-space()='Mercado Natural']");

  public static final Target SELECTOR_ORIGEN_NEGOCIO = Target.the("Selector Origen del negocio")
      .locatedBy("//input[@id='combo-a351be90-bef1-4413-a597-18122347c37a']");

  public static final Target OPCION_LLAMADA_ORIGEN = Target.the(
      "Opción Llamada en Origen del negocio")
      .locatedBy("//li[@id='opt-1609'][normalize-space()='Llamada']"
          + " | //ul[@id='listbox-a351be90-bef1-4413-a597-18122347c37a']//li[normalize-space()='Llamada']");

  // ── Botón editar producto ────────────────────────────────────────────────────

  /** Fila del tbody de la tabla de productos — clic aquí para seleccionarla */
  public static final Target BTN_EDITAR_PRODUCTO_CET = Target.the(
      "Fila tbody tabla productos CET")
      .locatedBy("//*[@id='M_Solicitud_VFF_XProducto']/div/div[2]/div[1]/table/tbody");

  /** Ícono lápiz que aparece tras seleccionar la fila */
  public static final Target ICONO_LAPIZ_PRODUCTO = Target.the("Ícono lápiz Editar Productos")
      .locatedBy("//*[@id='M_Solicitud_VFF_XProducto']/div/div[2]/div[3]/table/tbody/tr/th[1]/div/div/ul/li"
          + " | //li[@data-action='edit'][@title='Editar Productos']"
          + " | //li[@data-action='edit']//div[contains(@class,'ui-icon-pencil')]/..");

  // ── Botón Aprobar (Decisión Registrar Solicitud) ─────────────────────────────

  public static final Target RADIOBUTTON_APROBAR_DECISION = Target.the(
      "Radiobutton Aprobar en Decisión Registrar Solicitud")
      .locatedBy("//div[@data-render-xpath='M_Solicitud_VFF.M_ValidacionesdeControl.idPDecisRegistrarSolicitud']"
          + "//label[normalize-space()='Aprobar']"
          + " | //div[contains(@data-render-xpath,'idPDecisRegistrarSolicitud')]//label[normalize-space()='Aprobar']"
          + " | //div[contains(@data-render-xpath,'DecisionRegistrar')]//label[normalize-space()='Aprobar']");

  // ── Botón Siguiente ──────────────────────────────────────────────────────────

  public static final Target BTN_SIGUIENTE = Target.the("Botón Siguiente")
      .locatedBy("//input[@id='formButton1']"
          + " | //input[@value='Siguiente']"
          + " | //button[normalize-space()='Siguiente']");

  // ── Segunda pantalla: Solicitudes en Curso ───────────────────────────────────

  public static final Target BTN_CONSULTAR_HISTORIAL = Target.the(
      "Botón Consultar historial de casos")
      .locatedBy("//input[contains(@value,'Consultar historial')]"
          + " | //button[contains(normalize-space(),'Consultar historial')]"
          + " | //*[contains(normalize-space(),'Consultar historial de casos')]");

  public static final Target RADIOBUTTON_SI_CONTINUAR_SOLICITUD = Target.the(
      "Radiobutton Sí para ¿Desea Continuar con la Solicitud Actual?")
      .locatedBy("//div[contains(@data-render-xpath,'ContinuarSolActual') or contains(@data-render-xpath,'Continuar')]"
          + "//label[normalize-space()='Si']"
          + " | //label[normalize-space()='Si'][preceding::*[contains(normalize-space(),'Continuar con la Solicitud')][1]]");
}
