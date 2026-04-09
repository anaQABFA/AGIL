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

}
