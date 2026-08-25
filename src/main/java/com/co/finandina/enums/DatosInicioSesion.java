package com.co.finandina.enums;

import com.co.finandina.utils.LeerDatosExcel;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public enum DatosInicioSesion {

  DOMINIO("dominio"),
  USUARIO("usuario"),
  CONTRASENA("contrasena");

  private final String clave;
  private static final Map<DatosInicioSesion, String> VALORES;

  static {
    String nombreHoja = DatosInicioSesion.class.getSimpleName();
    Map<String, String> datosCrudos;
    try {
      datosCrudos = LeerDatosExcel.leerHoja(nombreHoja);
    } catch (Exception e) {
      throw new ExceptionInInitializerError(
          "Error al cargar la hoja '" + nombreHoja + "' del Excel: " + e.getMessage()
      );
    }

    Map<DatosInicioSesion, String> temporal = new EnumMap<>(DatosInicioSesion.class);
    for (DatosInicioSesion dato : values()) {
      String valor = datosCrudos.get(dato.clave);
      if (valor == null) {
        throw new ExceptionInInitializerError(
            "No se encontró la clave '" + dato.clave
                + "' en la hoja '" + nombreHoja + "'. "
                + "Claves disponibles en el Excel: " + datosCrudos.keySet()
        );
      }
      temporal.put(dato, valor);
    }
    VALORES = Collections.unmodifiableMap(temporal);
  }

  DatosInicioSesion(String clave) { this.clave = clave; }

  public String getClave() { return clave; }

  public String valor() { return VALORES.get(this); }
}
