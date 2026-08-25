package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaPrincipal {

  // ID original: ui-bizagi-wp-app-menu-logo-client
  // Fallback: barra de menú con "Bandeja de entrada" (siempre visible tras login)
  public static final Target LOGO_FINANDINA = Target.the(
          "Logo del banco finandina en la pagina principal")
      .locatedBy(
          "//*[@id='ui-bizagi-wp-app-menu-logo-client']"
          + " | //*[@id='ui-bizagi-wp-app-menu-logo']"
          + " | //*[contains(@class,'bz-logo') or contains(@class,'logo-client')]"
          + " | //*[@id='menuListAdmin']"
      );

  public static final Target TXT_BUSCAR = Target.the(
      "Campo de texto donde se ingresa el numero de solicitu para buscar")
      .locatedBy("//*[@id='menuQuery']");
  public static final Target BTN_BANDEJA_ENTRADA = Target.the("Boton para seleccionar opcion Bandeja de entrada")
      .locatedBy("//*[contains(text(), 'Bandeja')]");
  public static final Target MENU_NUEVO_CASO = Target.the("Menu para seleccionar opcion nuevo caso")
      .locatedBy("//*[contains(text(), 'Nuevo Caso')]");
  public static final Target MENU_NUEVO_CASO_SOLICITUD_CREDITO = Target.the(
          "Opcion dentro del menu de nuevo caso para seleccionar solicitud credito")
      .locatedBy("//li[@class='process']//span[contains(text(), 'Crear solicitud de cr')]");
  public static final Target MENU_NUEVO_CASO_FINANDINA = Target.the(
          "Opcion dentro del menu de nuevo caso para seleccionar el submenu finandina")
      .locatedBy("//*[contains(text(), 'Finandina')]");
  public static final Target MENU_NUEVO_CASO_FINANDINA_SOLICITUD_CREDITO = Target.the(
          "Opcion dentro del submenu finandina para seleccionar el submenu solicitud de credito")
      .locatedBy("//h3[contains(text(), 'Solicitud de Crédito Agil')]");
  public static final Target ENCABEZADO_DOCUMENTOS_NUEVO_CASO = Target.the(
          "Encabezado que muestra que estas en el menu de crear nuevo caso")
      .locatedBy("//a[contains(text(), 'Documentos')]");
  public static final Target RADIOBUTTON_NO_SOLICITU_CREDITO = Target.the(
          "Radiobutton para seleccionar la opcion no el menu de nuevo caso solicitud credito")
      .locatedBy("//label[normalize-space()='No']");
  public static final Target BUTTON_CREAR_SOLICITU_CREDITO = Target.the(
          "boton para cerar la solicitud de credito en el menu de nuevo caso solicitud credito")
      .locatedBy("//input[@value = 'Crear']");



}
