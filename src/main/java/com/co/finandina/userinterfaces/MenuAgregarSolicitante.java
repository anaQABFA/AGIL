package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class MenuAgregarSolicitante {

  public static final Target BTN_ADICCIONAR_SOLICITANTES = Target.the(
          "Boton para adiccionar un Solicitante")
      .locatedBy("//li[@title= 'Adicionar Solicitantes']");
  public static final Target ENCABEZADO_AGREGAR_SOLICITANTES = Target.the(
          "Encabezado que indica que se abrio el menu para agregar solicitante")
      .locatedBy("//span[contains(text(), 'Adicionar Solicitantes')]");
  public static final Target BTN_MAXIMIZAR_MENU_ADICCIONAR_SOLICITANTE = Target.the(
          "Boton para maximizar el menu para agregar Solicitante")
      .locatedBy("//*[contains(@class, 'titlebar-maximize')]");
  public static final Target RADIOBUTTON_NO_SOPORTE_DIGITAL_SOLICITANTE = Target.the(
          "Radiobutton para seleccionar la opcion no el menu de agregar solicitante")
      .locatedBy("//label[normalize-space()='No']");
  public static final Target SELECT_SOLICITANTE_TIPO_DOCUMENTO = Target.the(
          "Seleccionar tipo de documento solicitante")
      .locatedBy("//input[@id= 'combo-f9150c46-a4bd-4050-90bc-146e7a7a2710']");
  public static final Target OPCION_SOLICITANTE_TIPO_DOCUMENTO_CC = Target.the(
          "Seleccionar Cedula de ciudadania como opcion de tipo documento para el solicitante")
      .locatedBy("//li[@id= 'opt-4']");
  public static final Target TXT_SOLICITANTE_NUMERO_DOCUMENTO = Target.the(
          "Campo de texto donde se ingresa el numero de documento del solicitante")
      .locatedBy("//input[@aria-labelledby= 'label-129dbf5f-1c0b-4531-92f2-77ae3d0542be']");
  public static final Target TXT_SOLICITANTE_PRIMER_APELLIDO = Target.the(
          "Campo de texto donde se ingresa el primer apellido del solicitante")
      .locatedBy("//input[@aria-labelledby= 'label-d7d90133-db92-4d2e-9c67-f0dc7d2db8c0']");
  public static final Target SELECT_SOLICITANTE_ACTIVIDAD_ECONOMICA = Target.the(
          "Seleccionar actividad economica solicitante")
      .locatedBy("//input[@id= 'combo-66875003-c57a-4e2e-9bbc-7ebae00e246a']");
  public static final Target OPCION_SOLICITANTE_ACTIVIDAD_ECONOMICA_EMPLEADO = Target.the(
          "Seleccionar Empleado como opcion de actividad economica para el solicitante")
      .locatedBy("//li[@id= 'opt-1']");
  public static final Target TXT_SOLICITANTE_TELEFONO = Target.the(
          "Campo de texto donde se ingresa el Numero de telefono del solicitante")
      .locatedBy("//input[@aria-labelledby= 'label-3e66dc23-784a-426e-bdc9-6320514674aa']");
  public static final Target TXT_SOLICITANTE_CORREO_ELECTRONICO = Target.the(
          "Campo de texto donde se ingresa el correo electronico del solicitante")
      .locatedBy("//input[@aria-labelledby= 'label-04cb4be5-c13e-43c9-98c1-513f36cebc6e']");
  public static final Target TXT_SOLICITANTE_INGRESOS_BASICOS = Target.the(
          "Campo de texto donde se ingresa el ingreso basico del solicitante")
      .locatedBy("//input[@aria-labelledby= 'label-11a3a894-508a-49de-b32f-a1c708d83e68']");
  public static final Target TXT_SOLICITANTE_FECHA_NACIMIENTO = Target.the(
          "Campo de texto donde se ingresa la fecha de nacimiento del solicitante")
      .locatedBy("//input[@aria-labelledby= 'label-f8b6d3bd-0d4d-4877-9f4b-c426af8ef6d8']");
  public static final Target TXT_SOLICITANTE_FECHA_EXPEDICION = Target.the(
          "Campo de texto donde se ingresa la fecha de expedicion del documento del solicitante")
      .locatedBy("//input[@aria-labelledby= 'label-aa91ba32-e771-453c-8f8f-9c583799c687']");
  public static final Target BTN_SOLICITANTE_SUBIR_SOPORTE_CONSULTA_RIESGO = Target.the(
          "Boton que abre el menu donde esta el boton para subir el documento de soporte de la consulta de riesgo del solicitante")
      .locatedBy("//*[@data-render-xpath='PersonaNatural.Soportedeconsultariesgo']//a");
  public static final Target BTN_SUBIR_SOPORTE_CONSULTA_RIESGO = Target.the(
          "Boton para subir el documento de soporte de la consulta de riesgo del solicitante")
      .locatedBy("//input[@type='file']");
  public static final Target BTN_CONFIRMAR_SUBIR_SOPORTE_CONSULTA_RIESGO = Target.the(
          "Boton para confirmar la subida del documento de soporte de la consulta de riesgo del solicitante")
      .locatedBy("//*[@class= 'ui-button-text' and text()= 'Subir']");
  public static final Target BTN_GUARDAR_SOLICITANTE = Target.the(
          "Boton Guardar la informacion del solicitante")
      .locatedBy("//*[@class= 'ui-button-text' and text()= 'Guardar']");
  public static final Target BTN_EDITAR_SOLICITANTES = Target.the(
          "Boton para editar un Solicitante")
      .locatedBy("//li[@title= 'Editar Solicitantes']");

}
