package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaNuevoCasoSolicitudCredito {
  public static final Target ENCABEZADO_INFORMACION_BASICA = Target.the(
          "Encabezado de informacion basica que muestra que estas en la pagina de caso nuevo de solicitud de credito")
      .locatedBy("//a[contains(text(), 'basica de la solicitud')]");
  public static final Target BTN_ADICCIONAR_PRODUCTO = Target.the(
          "Boton para adiccionar un producto")
      .locatedBy("//li[@title= 'Adicionar Productos solicitados']");
  public static final Target ENCABAZADO_SOLICITANTE = Target.the(
          "Encabezado que muestra que aparecio el cuadro de solicitantes despues de agregar el producto")
      .locatedBy("//span[contains(text(), 'Solicitantes')]");
  public static final Target BTN_SIGUIENTE = Target.the(
          "Boton para de siguiente para registrar la solicitud")
      .locatedBy("//input[@id = 'formButton1']");
  public static final Target ENCABEZADO_MENU_INFORMACION_GENERAL = Target.the(
          "Encabezado del menu informacion general")
      .locatedBy("//*[@id = 'ui-id-12']");
  public static final Target TXT_NUMERO_SOLICITUD = Target.the(
          "Caja de texto con el numero de la solicitud")
      .locatedBy("//*[@data-render-xpath= 'Solicitud.NumeroSolicitud']//label[@class = 'readonly-control']");
}
