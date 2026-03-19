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
    // Nombre de la hoja = nombre del enum
    String nombreHoja = DatosInicioSesion.class.getSimpleName();

    // Leemos la hoja del Excel y obtenemos <variable, valor>
    Map<String, String> datosCrudos = LeerDatosExcel.leerHoja(nombreHoja);

    Map<DatosInicioSesion, String> temporal =
        new EnumMap<>(DatosInicioSesion.class);

    for (DatosInicioSesion dato : values()) {
      String valor = datosCrudos.get(dato.clave);
      if (valor == null) {
        throw new IllegalStateException(
            "No se encontró valor para la clave '" + dato.clave +
                "' en la hoja '" + nombreHoja + "' del archivo Excel"
        );
      }
      temporal.put(dato, valor);
    }

    VALORES = Collections.unmodifiableMap(temporal);
  }

  DatosInicioSesion(String clave) {
    this.clave = clave;
  }

  public String getClave() {
    return clave;
  }

  public String valor() {
    return VALORES.get(this);
  }
}