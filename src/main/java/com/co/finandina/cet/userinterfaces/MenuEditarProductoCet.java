package com.co.finandina.cet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Localizadores del modal "Editar Productos" — flujo CET (FinanFast - Vehículo CET).
 * XPaths extraídos directamente del DOM real de Bizagi.
 */
public class MenuEditarProductoCet {

  // ── Tipo Subproducto ──────────────────────────────────────────────────────────
  public static final Target SELECTOR_TIPO_SUBPRODUCTO = Target.the("Selector Tipo Subproducto")
      .locatedBy("//input[@id='combo-409b7090-4d0f-412c-b9b7-18de87526fc3']");

  public static final Target OPCION_CREDITO_VEHICULO_SUB = Target.the("Opción Crédito Vehículo")
      .locatedBy("//ul[@id='listbox-409b7090-4d0f-412c-b9b7-18de87526fc3']//li[@id='opt-11']");

  // ── Plazo (Meses) ─────────────────────────────────────────────────────────────
  public static final Target TXT_PLAZO = Target.the("Campo Plazo Meses")
      .locatedBy("//input[@aria-labelledby='label-f4fe6120-a489-4681-ac7f-f8371ef9541a']");

  // ── Origen de la Compra ───────────────────────────────────────────────────────
  public static final Target SELECTOR_ORIGEN_COMPRA = Target.the("Selector Origen de la Compra")
      .locatedBy("//input[@id='combo-f5ff4c4b-5a1e-4b7b-bb64-a2a0d49fc839']");

  public static final Target OPCION_CONCESIONARIO = Target.the("Opción Concesionario")
      .locatedBy("//ul[@id='listbox-f5ff4c4b-5a1e-4b7b-bb64-a2a0d49fc839']//li[@id='opt-6']");

  // ── ¿Es Crédito Comisión del FNG? ─────────────────────────────────────────────
  public static final Target RADIO_NO_CREDITO_FNG = Target.the("Radio No — Crédito Comisión FNG")
      .locatedBy("//div[@data-render-xpath='M_Solicitud_VFF.idDatosGenerales.bEsCreditoComisiondelFNG']"
          + "//label[normalize-space()='No']");

  // ── Tipo de Solicitud ─────────────────────────────────────────────────────────
  public static final Target RADIO_NUEVA_SOLICITUD = Target.the("Radio Nueva — Tipo de Solicitud")
      .locatedBy("//div[@data-render-xpath='idM_Vehiculo_FF.idP_TipoSolicitud']"
          + "//label[normalize-space()='Nueva']");

  // ── Ciudad Origen de Compra (autocomplete) ────────────────────────────────────
  public static final Target TXT_CIUDAD_ORIGEN_COMPRA = Target.the("Campo Ciudad Origen de Compra")
      .locatedBy("//div[@data-render-xpath='idM_Vehiculo_FF.idP_CiudadOrigenCompra']//input");

  // ── Concesionario (autocomplete) ──────────────────────────────────────────────
  public static final Target TXT_CONCESIONARIO = Target.the("Campo Concesionario")
      .locatedBy("//div[@data-render-xpath='idM_Vehiculo_FF.idM_CaracteristicaVehiculo.idP_Concesionario']//input");

  // ── Fasecolda: lupa, modal, referencia, buscar, fila resultado ────────────────
  public static final Target BTN_LUPA_FASECOLDA = Target.the("Botón lupa Matriz Fasecolda")
      .locatedBy("//div[@data-render-xpath='idM_Vehiculo_FF.idM_CaracteristicaVehiculo.idP_MatrizFasecolda']"
          + "//*[contains(@class,'ui-bizagi-render-search-btn')]"
          + " | //div[@data-render-xpath='idM_Vehiculo_FF.idM_CaracteristicaVehiculo.idP_MatrizFasecolda']"
          + "//span[contains(@class,'search') or contains(@class,'magnif') or contains(@class,'lupa')]"
          + " | //div[@data-render-xpath='idM_Vehiculo_FF.idM_CaracteristicaVehiculo.idP_MatrizFasecolda']"
          + "//button[@type='button']"
          + " | //div[@data-render-xpath='idM_Vehiculo_FF.idM_CaracteristicaVehiculo.idP_MatrizFasecolda']"
          + "//a[contains(@class,'search')]");

  public static final Target TXT_REFERENCIA_FASECOLDA = Target.the("Campo Referencia Fasecolda")
      .locatedBy("//input[@aria-labelledby='label-ff8a4d55-c762-4e98-9498-eb66adca27dc']");

  public static final Target BTN_BUSCAR_FASECOLDA = Target.the("Botón Buscar en modal Fasecolda")
      .locatedBy("//div[contains(@class,'ui-dialog')][contains(.,'Criterio de Búsqueda')]"
          + "//button[normalize-space()='Buscar']");

  public static final Target FILA_RESULTADO_FASECOLDA = Target.the("Primera fila resultado Fasecolda")
      .locatedBy("//div[contains(@class,'ui-dialog')][contains(.,'Criterio de Búsqueda')]"
          + "//tbody[@data-bizagi-component='rows']/tr[1]");

  // ── Opciones autocomplete (primer li del dropdown) ──────────────────────────────
  // El ul autocomplete tiene id sg-{aria-labelledby-guid} y li clase ui-bizagi-render-search-item
  public static final Target OPCION_AUTOCOMPLETE_CIUDAD = Target.the("Primera opción autocomplete Ciudad")
      .locatedBy("//ul[@id='sg-997ecd6a-f711-40b0-bc71-d6d481da1d67']//li[contains(@class,'ui-bizagi-render-search-item')][1]"
          + " | //ul[contains(@class,'ui-autocomplete') and contains(@id,'sg-')]//li[contains(@class,'ui-bizagi-render-search-item')][1]"
          + " | //ul[contains(@class,'ui-autocomplete')]//li[contains(@class,'ui-menu-item')][1]");

  public static final Target OPCION_AUTOCOMPLETE_CONCESIONARIO = Target.the("Primera opción autocomplete Concesionario")
      .locatedBy("//ul[contains(@class,'ui-autocomplete') and contains(@id,'sg-')]//li[contains(@class,'ui-bizagi-render-search-item')][1]"
          + " | //ul[contains(@class,'ui-autocomplete')]//li[contains(@class,'ui-menu-item')][1]");

  // ── Año Modelo Vehículo ───────────────────────────────────────────────────────
  public static final Target TXT_ANIO_MODELO = Target.the("Campo Año Modelo Vehículo")
      .locatedBy("//input[@aria-labelledby='label-732ccfc9-9d0b-4afd-8b1b-2ab35f60f10a']");

  // ── Uso del Vehículo ─────────────────────────────────────────────────────────
  public static final Target SELECTOR_USO_VEHICULO = Target.the("Selector Uso del Vehículo")
      .locatedBy("//input[@id='combo-e8db6592-78f7-4d6c-adb9-ddada66c3212']");

  public static final Target OPCION_PARTICULAR_USO = Target.the("Opción Particular — Uso del Vehículo")
      .locatedBy("//ul[@id='listbox-e8db6592-78f7-4d6c-adb9-ddada66c3212']//li[@id='opt-1']");

  // ── Estado del Vehículo ───────────────────────────────────────────────────────
  public static final Target SELECTOR_ESTADO_VEHICULO = Target.the("Selector Estado del Vehículo")
      .locatedBy("//input[@id='combo-13c16d5f-ca39-4402-8f9e-2738e3302c3f']");

  public static final Target OPCION_NUEVO_ESTADO = Target.the("Opción Nuevo — Estado del Vehículo")
      .locatedBy("//ul[@id='listbox-13c16d5f-ca39-4402-8f9e-2738e3302c3f']//li[@id='opt-1']");

  // ── ¿Es Vehículo de Carga? ────────────────────────────────────────────────────
  public static final Target RADIO_NO_VEHICULO_CARGA = Target.the("Radio No — Vehículo de Carga")
      .locatedBy("//div[@data-render-xpath='idM_Vehiculo_FF.idM_CaracteristicaVehiculo.bEsVehiculodeCarga']"
          + "//label[normalize-space()='No']");

  // ── Línea Verde ───────────────────────────────────────────────────────────────
  public static final Target SELECTOR_LINEA_VERDE = Target.the("Selector Línea Verde")
      .locatedBy("//input[@id='combo-39860838-2c2e-40af-ae58-6b5de493432f']");

  public static final Target OPCION_VEHICULO_ELECTRICO_LINEA = Target.the("Opción Vehículo eléctrico")
      .locatedBy("//ul[@id='listbox-39860838-2c2e-40af-ae58-6b5de493432f']//li[@id='opt-1']");

  public static final Target OPCION_VEHICULO_HIBRIDO_LINEA = Target.the("Opción Vehículo híbrido")
      .locatedBy("//ul[@id='listbox-39860838-2c2e-40af-ae58-6b5de493432f']//li[@id='opt-2']");

  public static final Target OPCION_GASOLINA_LINEA = Target.the("Opción Gasolina")
      .locatedBy("//ul[@id='listbox-39860838-2c2e-40af-ae58-6b5de493432f']//li[@id='opt-52']");

  public static final Target OPCION_DIESEL_LINEA = Target.the("Opción Diesel")
      .locatedBy("//ul[@id='listbox-39860838-2c2e-40af-ae58-6b5de493432f']//li[@id='opt-53']");

  public static final Target OPCION_GAS_LINEA = Target.the("Opción Gas")
      .locatedBy("//ul[@id='listbox-39860838-2c2e-40af-ae58-6b5de493432f']//li[@id='opt-54']");

  // ── Monto Cuota Inicial ───────────────────────────────────────────────────────
  public static final Target TXT_MONTO_CUOTA_INICIAL = Target.the("Campo Monto Cuota Inicial")
      .locatedBy("//input[@aria-labelledby='label-fc82079c-c207-423b-89ec-cdaa138dcee1']");

  // ── Tipo Plan de Vehículo ────────────────────────────────────────────────────────
  public static final Target SELECTOR_TIPO_PLAN_VEHICULO = Target.the("Selector Tipo Plan de Vehículo")
      .locatedBy("//input[@id='combo-76f0e0c2-8f7d-4e90-8c11-5b4c50e5f3a1']");

  public static final Target OPCION_TRADICIONAL_PLAN = Target.the("Opción Tradicional — Plan de Vehículo")
      .locatedBy("//*[@id='dd-combo-76f0e0c2-8f7d-4e90-8c11-5b4c50e5f3a1']//li[@id='opt-1']"
          + " | //ul[@id='listbox-76f0e0c2-8f7d-4e90-8c11-5b4c50e5f3a1']//li[@id='opt-1']"
          + " | //*[contains(@id,'dd-combo-76f0e0c2')]//li[@id='opt-1']");

  // ── Botón Calcular ────────────────────────────────────────────────────────────
  public static final Target BTN_CALCULAR_GARANTIA = Target.the("Botón Calcular Monto Comercial")
      .locatedBy("//input[contains(@value,'Calcular Monto Comercial')]"
          + " | //input[contains(@title,'Calcular Monto Comercial')]"
          + " | //input[@class[contains(.,'btn_msteel')]]");

  // ── Guardar / Cancelar ────────────────────────────────────────────────────────
  public static final Target BTN_GUARDAR = Target.the("Botón Guardar Editar Productos")
      .locatedBy("//div[contains(@class,'ui-dialog')][contains(.,'Editar Productos')]"
          + "//button[normalize-space()='Guardar']");

  public static final Target BTN_CANCELAR = Target.the("Botón Cancelar Editar Productos")
      .locatedBy("//div[contains(@class,'ui-dialog')][contains(.,'Editar Productos')]"
          + "//button[normalize-space()='Cancelar']");
}
