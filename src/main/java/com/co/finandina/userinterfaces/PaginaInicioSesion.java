package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaInicioSesion {

  public static final Target SELEC_DOMINIO = Target.the("Selec para seleccionar el dominio")
      .located(By.id("domain"));
  public static final Target TXT_USUARIO = Target.the("Campo de texto para ingresar el usuario")
      .located(By.id("user"));
  public static final Target TXT_CONTRASENA = Target.the("Campo de texto para ingresar LA CONTRASEÑA")
      .located(By.id("password"));
  public static final Target BTN_INGRESAR = Target.the("Boton de Ingresar para realizar el inicio de sesion")
      .located(By.id("btn-login"));


}
