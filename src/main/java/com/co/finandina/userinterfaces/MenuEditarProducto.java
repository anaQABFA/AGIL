package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class MenuEditarProducto {

  public static final Target ENCABEZADO_EDITAR_PRODUCTO = Target.the(
          "Encabezado que indica que se abrio el menu para editar producto")
      .locatedBy("//span[contains(text(), 'Editar Producto')]");
  public static final Target BTN_MAXIMIZAR_MENU_EDITAR_PRODUCTO = Target.the(
          "Boton para maximizar el menu para editar producto")
      .locatedBy("//*[contains(@class, 'titlebar-maximize')]");
  public static final Target TXT_PLAZO = Target.the(
          "Campo de texto en el que se ingresa el plazo")
      .locatedBy("//input[@aria-labelledby= 'label-745c8d34-983f-43ba-8f93-7bd5e7657c12']");
  public static final Target SELECTOR_ORIGEN_COMPRA = Target.the(
          "Selector de origen compra")
      .locatedBy("//input[@id = 'combo-6ffa0c18-4dd9-485d-a515-c30742928867']");
  public static final Target OPCION_CONCESIONARIO_ORIGEN_COMPRA = Target.the(
          "Opcion Concesionario para origen compra")
      .locatedBy("//LI[@id = 'opt-6']");
  public static final Target SELECTOR_DEPARTAMENTO = Target.the(
          "Selector de departamento")
      .locatedBy("//input[@id = 'combo-79b3952e-34fb-439e-9cef-3c8329f8bc6d']");
  public static final Target OPCION_BOGOTA_DEPARTAMENTO = Target.the(
          "Opcion Bogota para el departamento")
      .locatedBy("//LI[@id = 'opt-33']");
  public static final Target SELECTOR_CIUDAD = Target.the(
          "Selector de Ciudad")
      .locatedBy("//input[@id = 'combo-79dd672f-fcef-4b26-9c15-796751e0ca17']");
  public static final Target OPCION_BOGOTA_CIUDAD = Target.the(
          "Opcion Bogota para la ciudad")
      .locatedBy("//LI[@id = 'opt-57']");
  public static final Target SELECTOR_CONCESIONARIO = Target.the(
          "Selector de concesionario")
      .locatedBy("//input[@id = 'combo-9b7dff0a-3566-4454-a447-3ebd3f7cb446']");
  public static final Target OPCION_AG_OMEGA_SAS_CONCESIONARIO = Target.the(
          "Opcion AG OMEGA SAS para concesionario")
      .locatedBy("//LI[@id = 'opt-35565']");
  public static final Target BTN_BUSCAR_FACECOLDA = Target.the(
          "Boton para abrir el menu buscar facecolda")
      .locatedBy("//div[@data-render-xpath= 'VehiculoSolicitado.TipoMatrizFasecolda']//button[@type = 'button']");
  public static final Target TXT_REFERENCIA_FACECOLDA = Target.the(
          "Caja de texto donde se ingresa la referencia del facecolda")
      .locatedBy("//input[@aria-labelledby = 'label-ff8a4d55-c762-4e98-9498-eb66adca27dc']");
  public static final Target BOTON_BUSCAR_REFERENCIA_FACECOLDA = Target.the(
          "Boton para buscar la referencia del facecolda")
      .locatedBy("//span[normalize-space()='Buscar']");
  public static final Target FILA_FACECFOLDA = Target.the(
          "Fila del facecolda filtrado")
      .locatedBy("//div[@data-render-xpath= 'searchForma6306d87-2634-45f0-9ac4-3f9b1e0006d0']//*[@data-bizagi-component= 'rows']");
  public static final Target TXT_MODELO = Target.the(
          "Caja de texto donde va el modelo")
      .locatedBy("//input[@aria-labelledby = 'label-ada32b41-e9e6-4dbd-9e87-1bb3077b0296']");
  public static final Target TXT_MONTO_CUOTA_INICIAL = Target.the(
          "Caja de texto donde ingresa el monto de la cuota inicial")
      .locatedBy("//input[@aria-labelledby  = 'label-b564c764-c2f8-4ad3-baeb-3a9bcfe7df3c']");
  public static final Target RADIOBUTTON_NO_VEHICULO_CARGA = Target.the(
          "Radiobuto No Vehiculo carga")
      .locatedBy("//div[@data-render-xpath= 'VehiculoSolicitado.VehiculodeCarga']//label[normalize-space()='No']");
  public static final Target BTN_CALCULAR_GARANTIA = Target.the(
          "Boton para calcular el la garantia")
      .locatedBy("//input[@title = 'Calcular Monto comercial de la garantía']");
  public static final Target SELECTOR_TIPO_LINEA_VEHICULO = Target.the(
          "Selector tipo linea vehiculo")
      .locatedBy("//input[@id= 'combo-a1794aa7-d47a-4289-84b7-b6074f932f94']");
  public static final Target OPCION_VEHICULO_ELECTRICO_TIPO_LINEA_VEHICULO = Target.the(
          "Opcion Vehiculo electrico tipo linea vehiculo")
      .locatedBy("//li[@id= 'opt-1']");
  public static final Target SELECTOR_PLAN_VEHICULO = Target.the(
          "Selector plan vehiculo")
      .locatedBy("//input[@id= 'combo-4fb0b4df-455f-495c-9561-d5b6f7779124']");
  public static final Target OPCION_TRADICIONAL_PLAN_VEHICULO = Target.the(
          "Opcion Tradicional plan vehiculo")
      .locatedBy("//li[@id= 'opt-661']");
  public static final Target OPCION_VACIA_PLAN_VEHICULO = Target.the(
          "Opcion vacia plan vehiculo para refrescar la pagina y que se muestre el rediobutton de vehiculo de carga")
      .locatedBy("//li[@id= 'opt-']");
  public static final Target SELECTOR_DIA_PAGO_CREDITO = Target.the(
          "Selector dia del pago del credito")
      .locatedBy("//input[@id= 'combo-2754cf53-46c8-4317-99ea-ba3ececc4d24']");
  public static final Target OPCION_5_CADA_MES_DIA_PAGO_CREDITO = Target.the(
          "Opcion 5 de cada mes como dia de pago del credito")
      .locatedBy("//li[@id= 'opt-1']");
  public static final Target BTN_GUARDAR = Target.the(
          "Boton guardar")
      .locatedBy("//span[contains(text(), 'Guardar')]");
  public static final Target RADIOBUTTON_SI_ACEPTAR_PRODUCTO = Target.the(
          "Radiobuto Si para aceptar producto")
      .locatedBy("//div[@data-render-xpath= 'AceptaProducto']//label[normalize-space()='Si']");
  public static final Target BTN_RECALCUAL_CUOTA = Target.the(
          "Boton Recalcular cuota")
      .locatedBy("//input[@title = 'Re Calcular Cuota']");
  public static final Target RADIOBUTTON_NO_INCLUYE_GPS = Target.the(
          "Radiobuto No para incluye GPS")
      .locatedBy("//div[@data-render-xpath= 'idGPS.bIncluyeGPS']//label[normalize-space()='No']");
  public static final Target SELECTOR_DEPARTAMENTO_CIRCULACION = Target.the(
          "Selector departamento de circulacion")
      .locatedBy("//input[@id = 'combo-02f1494b-b590-4afa-9eba-301282cf9a36']");
  public static final Target OPCION_CUNDINAMARCA_DEPARTAMENTO_CIRCULACION = Target.the(
          "Opcion Cundinamarca para el selector departamento de circulacion")
      .locatedBy("//li[@id = 'opt-14']");
  public static final Target SELECTOR_CIUDAD_CIRCULACION = Target.the(
          "Selector ciudad de circulacion")
      .locatedBy("//input[@id = 'combo-78ca6260-de58-4c68-8f87-d037369a9221']");
  public static final Target OPCION_CHIA_CIUDAD_CIRCULACION = Target.the(
          "Opcion CHIA para el selector ciudad de circulacion")
      .locatedBy("//li[@id = 'opt-101']");
  public static final Target SELECTOR_FECHA_CORTE = Target.the(
          "Selector fecha corte")
      .locatedBy("//input[@id = 'combo-73f504e6-218f-477f-a514-7d00548cce6e']");
  public static final Target OPCION_GRUPO_LIQUIDACION_FECHA_CORTE = Target.the(
          "Opcion Grupo de liquidacion dia 2 para el selector fecha corte")
      .locatedBy("//li[@id = 'opt-1']");
  public static final Target SELECTOR_PERIODO_CUOTA_MANEJO = Target.the(
          "Selector periodo cuota de manejo")
      .locatedBy("//input[@id = 'combo-ffac96fd-c87f-476d-90d5-13c5120c6fdc']");
  public static final Target OPCION_MENSUAL_PERIODO_CUOTA_MANEJO = Target.the(
          "Opcion Mensual para el selector periodo cuota de manejo")
      .locatedBy("//li[@id = 'opt-1']");
  public static final Target SELECTOR_LUGAR_ENTREGA = Target.the(
          "Selector lugar de entrega de la tarjeta")
      .locatedBy("//input[@id = 'combo-c9d1ac58-f9e7-4ed8-8e3e-62e92232b33e']");
  public static final Target OPCION_DIRECCION_RECIDENCIA_LUGAR_ENTREGA = Target.the(
          "Opcion Direccion de residencia para el selector periodo cuota de manejo")
      .locatedBy("//li[@id = 'opt-1']");
  public static final Target TXT_VALOR_CUOTA_MANEJO = Target.the(
          "Campo de texto donde se ingresa el valor de la cuota de manejo")
      .locatedBy("//input[@aria-labelledby = 'label-3a15bd26-2a3a-461d-b70b-ba447987a90c']");






}
