package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCompletarInformacionSolicitud {

  public static final Target ENCABEZADO_INFORMACION_BASICA = Target.the(
          "Encabezado de informacion basica que muestra que estas en la pagina de completar informacion solicitante")
      .locatedBy("//a[contains(text(), 'sica de la solicitud')]");
  public static final Target FILA_INFORMACION_SOLICITANTE = Target.the(
          "Fila que selecciona la informacion del solicitante")
      .locatedBy("//div[@id = 'Solicitud_Participantes']//*[@data-bizagi-component  = 'rows']");
  public static final Target BTN_EDITAR_INFORMACION_SOLICITANTE = Target.the(
          "Boton para editar la informacion del solicitante")
      .locatedBy("//li[@alt= 'Editar Solicitantes']");
  public static final Target FILA_INFORMACION_Producto = Target.the(
          "Fila que selecciona la informacion del producto")
      .locatedBy("//div[@id = 'Solicitud_ProductosSolicitados']//*[@data-bizagi-component  = 'rows']");
  public static final Target BTN_EDITAR_INFORMACION_PRODUCTO = Target.the(
          "Boton para editar la informacion del producto")
      .locatedBy("//li[@alt= 'Editar Productos solicitados']");
  public static final Target Encabezado_SOLICITUD_CURSO = Target.the(
          "Encabezado solicitud en curso")
      .locatedBy("//a[@title= 'Solicitudes en curso']");
  public static final Target RADIOBUTTON_SI_SOLICITUD_CURSO = Target.the(
          "Radiobutton Si continuar con la solicitud en curso")
      .locatedBy("//div[@data-render-xpath = 'Solicitud.VariablesControl.ContinuarSolActual']//label[normalize-space()='Si']");
  public static final Target BTN_SIGUIENTE = Target.the(
          "Boton Siguiente")
      .locatedBy("//input[@id = 'formButton1']");
  public static final Target BTN_ACEPTAR = Target.the(
          "Boton Aceptar")
      .locatedBy("//*[contains(text(), 'Aceptar')]");
  public static final Target TXT_TRAZABILIDAD = Target.the(
          "Campo de texto Trazabilidad")
      .locatedBy("//*[@aria-labelledby = 'label-65a50a73-50cc-4cd4-8cf6-58174a9fabf3']");
  public static final Target CELDAS_INFORMACION_PRODUCTOS = Target.the(
          "Celdas informacion productos")
      .locatedBy("//div[@id = 'Solicitud_ProductosSolicitados']//*[@data-bizagi-component = 'cells']");
  public static final Target BTN_EDITAR_INFORMACION_PRODUCTOS_OFRECIDOS = Target.the(
          "Boton para editar la informacion de los productos ofrecidos")
      .locatedBy("//li[contains(@alt, 'Editar Productos Ofrecidos')]");

}
