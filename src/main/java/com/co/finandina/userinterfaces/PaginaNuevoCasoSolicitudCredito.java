package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaNuevoCasoSolicitudCredito {

  public static final Target ENCABEZADO_INFORMACION_BASICA = Target.the(
          "Encabezado de informacion basica que muestra que estas en la pagina de caso nuevo de solicitud de credito")
      .locatedBy("//a[contains(text(), 'basica de la solicitud')]");
  public static final Target BTN_ADICCIONAR_PRODUCTO = Target.the(
          "Boton para adiccionar un producto")
      .locatedBy("//li[@title= 'Adicionar Productos solicitados']");
  public static final Target ENCABEZADO_AGREGAR_PRODUCTO = Target.the(
          "Encabezado que indica que se abrio el menu para agregar producto")
      .locatedBy("//span[contains(text(), 'Adicionar Productos solicitados')]");
  public static final Target SELECT_PRODUCTO = Target.the(
          "Seleccionar producto a agregar")
      .locatedBy("//input[@id= 'combo-3853eb2e-cb69-473a-b656-43446739687c']");
  public static final Target SELECT_SUBPRODUCTO = Target.the(
          "Seleccionar subproducto a agregar")
      .locatedBy("//input[@id= 'combo-f6c81228-3f24-4ae5-8eff-d481b0482456']");
  public static final Target OPCION_PRODUCTO_CREDITO_VEHICULO = Target.the(
          "Seleccionar credito vehiculo como opcion de producto")
      .locatedBy("//li[@id= 'opt-4']");
  public static final Target OPCION_SUBPRODUCTO_CREDITO_VEHICULO_CREDITO_VEHICULO = Target.the(
          "Seleccionar credito vehiculo como opcion de subproducto para el producto credito vehiculo")
      .locatedBy("//li[@id= 'opt-11']");
  public static final Target OPCION_SUBPRODUCTO_CREDITO_VEHICULO_lEASIN_VEHICULOI = Target.the(
          "Seleccionar leasing vehiculo como opcion de subproducto para el producto credito vehiculo")
      .locatedBy("//li[@id= 'opt-12']");
  public static final Target OPCION_PRODUCTO_LIBRANZA = Target.the(
          "Seleccionar libranza como opcion de producto")
      .locatedBy("//li[@id= 'opt-5']");
  public static final Target OPCION_PRODUCTO_LIBRE_INVERSION = Target.the(
          "Seleccionar libre inversion como opcion de producto")
      .locatedBy("//li[@id= 'opt-6']");
  public static final Target OPCION_PRODUCTO_TARJETA_CREDITO = Target.the(
          "Seleccionar tarjeta de credito como opcion de producto")
      .locatedBy("//li[@id= 'opt-8']");
  public static final Target SELECT_CREDITO_VEHICULO_EVENTO = Target.the(
          "Seleccionar evento a agregar")
      .locatedBy("//input[@id= 'combo-045e43a5-6bea-4a46-b9d4-ff4bd3938dfb']");
  public static final Target OPCION_CREDITO_VEHICULO_EVENTO_NINGUNO = Target.the(
          "Seleccionar Ninguno como opcion de evento para el producto credito vehiculo")
      .locatedBy("//li[@id= 'opt-3']");
  public static final Target BTN_GUARDAR_PRODUCTO = Target.the(
          "Boton para guardar el producto agregado")
      .locatedBy("//*[contains(text(), 'Guardar')]");
  public static final Target ENCABAZADO_SOLICITANTE = Target.the(
          "Encabezado que muestra que aparecio el cuadro de solicitantes despues de agregar el producto")
      .locatedBy("//span[contains(text(), 'Solicitantes')]");

}
