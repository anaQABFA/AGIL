package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCompletarInformacionSolicitud {

  public static final Target ENCABEZADO_INFORMACION_BASICA = Target.the(
          "Encabezado de informacion basica que muestra que estas en la pagina de caso nuevo de solicitud de credito")
      .locatedBy("//a[contains(text(), 'sica de la solicitud')]");
}
