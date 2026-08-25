package com.co.finandina.enums;

import com.co.finandina.utils.LeerDatosExcel;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public enum DatosProducto {

  PRODUCTO("producto"),
  SUBPRODUCTO("subproducto"),
  EVENTO("evento"),
  PLAZO("plazo"),
  ORIGEN_COMPRA("origenCompra"),
  DEPARTAMENTO("departamento"),
  CIUDAD("ciudad"),
  CONCESIONARIO("concesionario"),
  FACECOLDA("facecolda"),
  MODELO("modelo"),
  MONTO_CUOTA_INICIAL("montoCuotaInicial"),
  TIPO_LINEA_VEHICULO("tipoLineaVehiculo"),
  PLAN_VEHICULO("planVehiculo"),
  DIA_PAGO_CREDITO("diaPagoCredito"),
  DEPARTAMENTO_CIRCULACION("departamentoCirculacion"),
  CIUDAD_CIRCULACION("ciudadCirculacion"),
  FECHA_CORTE("fechaCorte"),
  PERIODO_CUOTA_MANEJO("periodoCuotaManejo"),
  LUGAR_ENTREGA("lugarEntrega"),
  VALOR_CUOTA_MANEJO("valorCuotaManejo");

  private final String clave;
  private static final Map<DatosProducto, String> VALORES;

  static {
    String nombreHoja = DatosProducto.class.getSimpleName();
    Map<String, String> datosCrudos;
    try {
      datosCrudos = LeerDatosExcel.leerHoja(nombreHoja);
    } catch (Exception e) {
      throw new ExceptionInInitializerError(
          "Error al cargar la hoja '" + nombreHoja + "' del Excel: " + e.getMessage()
      );
    }

    Map<DatosProducto, String> temporal = new EnumMap<>(DatosProducto.class);
    for (DatosProducto dato : values()) {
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

  DatosProducto(String clave) { this.clave = clave; }

  public String getClave() { return clave; }

  public String valor() { return VALORES.get(this); }
}
