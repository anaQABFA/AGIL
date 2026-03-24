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
}
