package com.co.finandina.cet.enums;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/**
 * Datos de inicio de sesión leídos desde DatosFF.xlsx → hoja "DatosInicioSesion".
 */
public enum DatosInicioSesionFF {

  DOMINIO("dominio"),
  USUARIO("usuario"),
  CONTRASENA("contrasena");

  private final String clave;
  private static final Map<DatosInicioSesionFF, String> VALORES;

  static {
    String nombreHoja = "DatosInicioSesion";
    Map<String, String> datosCrudos;
    try {
      datosCrudos = LeerDatosExcelFF.leerHoja(nombreHoja);
    } catch (Exception e) {
      throw new ExceptionInInitializerError(
          "Error al cargar la hoja '" + nombreHoja + "' del DatosFF.xlsx: " + e.getMessage());
    }

    Map<DatosInicioSesionFF, String> temporal = new EnumMap<>(DatosInicioSesionFF.class);
    for (DatosInicioSesionFF dato : values()) {
      String valor = datosCrudos.get(dato.clave);
      if (valor == null) {
        throw new ExceptionInInitializerError(
            "No se encontró la clave '" + dato.clave + "' en la hoja '" + nombreHoja + "'.");
      }
      temporal.put(dato, valor);
    }
    VALORES = Collections.unmodifiableMap(temporal);
  }

  DatosInicioSesionFF(String clave) { this.clave = clave; }

  public String getClave() { return clave; }

  public String valor() { return VALORES.get(this); }
}
