package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaBandejaEntrada {


  public static final Target CONTENEDOR_BANDEJA_ENTRADA = Target.the(
      "Contenedor que muestra los encabezados de la bandeja de entrada")
      .locatedBy("//*[@class = 'floatThead-container']");
  // El <a> con el número de caso contiene inputs hidden — usar normalize-space() no text()
  public static final Target CONTENEDOR_NUMERO_SOLICITUD = Target.the(
      "Contenedor que muestra el numero de solicitud")
      .locatedBy("//a[@class = 'ui-bizagi-wp-app-inbox-activity-name ui-bizagi-show-white-spaces'][contains(normalize-space(), '{0}')]"
          + " | //*[@class = 'ui-bizagi-wp-app-inbox-activity-name ui-bizagi-show-white-spaces'][contains(normalize-space(), '{0}')]");
  // Confirmado en DOM: span.ui-bizagi-wp-app-inbox-activity-name con ese texto
  public static final Target TXT_COMPLEMENTAR_INFORMACION_SOLICITUD = Target.the(
      "Campo de texto que muestra el estado de solicitud Complementar informacion de solicitud")
      .locatedBy("//span[@class='ui-bizagi-wp-app-inbox-activity-name'][contains(normalize-space(),'Complementar información solicitud')]"
          + " | //span[contains(@class,'inbox-activity-name')][contains(normalize-space(),'Complementar información solicitud')]");
  public static final Target TXT_COMPLETAR_INFORMACION_ADICIONAL = Target.the(
      "Campo de texto que muestra el estado de solicitud Completar informacion de adiccionar")
      .locatedBy("//span[@class='ui-bizagi-wp-app-inbox-activity-name'][contains(normalize-space(),'Completar información adicional')]"
          + " | //span[contains(@class,'inbox-activity-name')][contains(normalize-space(),'Completar información adicional')]");




  public static final Target TXT_ANALIZAR_SOLICITUD = Target.the(
      "Enlace Analizar Solicitud en la bandeja de entrada")
      .locatedBy("//span[contains(., 'Analizar Solicitud')] | //a[contains(., 'Analizar Solicitud')]");

}