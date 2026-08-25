package com.co.finandina.cet.enums;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/**
 * Datos del producto leídos desde DatosFF.xlsx → hoja "DatosProducto".
 */
public enum DatosProductoFF {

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
  LINEA_VERDE("Línea Verde"),
  PLAN_VEHICULO("planVehiculo"),
  DIA_PAGO_CREDITO("diaPagoCredito"),
  DEPARTAMENTO_CIRCULACION("departamentoCirculacion"),
  CIUDAD_CIRCULACION("ciudadCirculacion"),
  FECHA_CORTE("fechaCorte"),
  PERIODO_CUOTA_MANEJO("periodoCuotaManejo"),
  LUGAR_ENTREGA("lugarEntrega"),
  VALOR_CUOTA_MANEJO("valorCuotaManejo"),
  ES_CREDITO_COMISION_FNG("¿Es Crédito Comisión del FNG?"),
  TIPO_SOLICITUD("Tipo de Solicitud"),
  USO_VEHICULO("Uso del Vehículo"),
  ESTADO_VEHICULO("Estado del Vehículo"),
  ES_VEHICULO_CARGA("¿Es vehículo de carga");

  private final String clave;
  private static final Map<DatosProductoFF, String> VALORES;

  static {
    String nombreHoja = "DatosProducto";
    Map<String, String> datosCrudos;
    try {
      datosCrudos = LeerDatosExcelFF.leerHoja(nombreHoja);
    } catch (Exception e) {
      throw new ExceptionInInitializerError(
          "Error al cargar la hoja '" + nombreHoja + "' del DatosFF.xlsx: " + e.getMessage());
    }

    Map<DatosProductoFF, String> temporal = new EnumMap<>(DatosProductoFF.class);
    for (DatosProductoFF dato : values()) {
      String valor = datosCrudos.get(dato.clave);
      if (valor == null) {
        throw new ExceptionInInitializerError(
            "No se encontró la clave '" + dato.clave + "' en la hoja '" + nombreHoja + "'. "
                + "Claves disponibles: " + datosCrudos.keySet());
      }
      temporal.put(dato, valor);
    }
    VALORES = Collections.unmodifiableMap(temporal);
  }

  DatosProductoFF(String clave) { this.clave = clave; }

  public String getClave() { return clave; }

  public String valor() { return VALORES.get(this); }
}
