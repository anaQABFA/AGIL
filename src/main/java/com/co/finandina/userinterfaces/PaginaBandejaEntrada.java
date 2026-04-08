package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaBandejaEntrada {


  public static final Target CONTENEDOR_BANDEJA_ENTRADA = Target.the(
      "Contenedor que muestra los encabezados de la bandeja de entrada")
      .locatedBy("//*[@class = 'floatThead-container']");
  public static final Target CONTENEDOR_NUMERO_SOLICITUD = Target.the(
      "Contenedor que muestra el numero de solicitud")
      .locatedBy("//*[@class = 'ui-bizagi-wp-app-inbox-activity-name ui-bizagi-show-white-spaces'][contains(text(), '{0}')]");
  public static final Target TXT_COMPLETAR_INFORMACION_SOLICITUD = Target.the(
      "Campo de texto que muestra el estado de solicitud Completar informacion de solicitud")
      .locatedBy("//span[contains(., 'Complementar información solicitud')]");



}
