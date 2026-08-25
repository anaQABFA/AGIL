package com.co.finandina.enums;

import com.co.finandina.utils.LeerDatosExcel;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public enum DatosSolicitante {

  TIPO_DOCUMENTO("tipoDocumento"),
  NUMERO_DOCUMENTO("numeroDocumento"),
  PRIMER_APELLIDO("primerApellido"),
  ACTIVIDAD_ECONOMICA("actividadEconomica"),
  TELEFONO("telefono"),
  CORREO_ELECTRONICO("correoElectronico"),
  INGRESOS_BASICOS("ingresosBasicos"),
  FECHA_NACIMIENTO("fechaNacimiento"),
  FECHA_EXPEDICION("fechaExpedicion"),
  ESTADO_CIVIL("estadoCivil"),
  DEPARTAMENTO_NACIMIENTO("departamentoNacimiento"),
  CIUDAD_NACIMIENTO("ciudadNacimiento"),
  CIUDAD_EXPEDICION_DOCUMENTO("ciudadExpedicionDocumento"),
  DEPARTAMENTO_RECIDENCIA("departamentoResidencia"),
  CIUDAD_RECIDENCIA("ciudadResidencia"),
  FECHA_ANTIGUEDAD_DOMICILIO("fechaAntiguedadDomicilio"),
  TIPO_VIVIENDA("tipoVivienda"),
  VEREDA("vereda"),
  TIPO_CONTRATO("tipoContrato"),
  FECHA_INICIO_ACTIVIDAD("fechaInicioActividad"),
  FECHA_INGRESO_TRABAJO_ACTUAL("fechaIngresoTrabajoActual"),
  FECHA_INGRESO_TRABAJO_ANTERIOR("fechaingresoTrabajoAnterior"),          // i minúscula — igual al Excel
  FECHA_FINALIZACION_TRABAJO_ANTERIOR("FechaFinalizacionTrabajoAnterior"), // F mayúscula — igual al Excel
  EMPLEADOR_ANTERIOR("EmpleadorAnterior"),                                 // E mayúscula — igual al Excel
  TIPO_PROFESION("tipoProfesion"),
  TIPO_OCUPACION("tipoOcupacion"),
  TIPO_CIIU("tipoCiiu"),
  TIPO_SECTOR_ECONOMICO("tipoSectorEconomico"),
  TOTAL_ACTIVOS("totalActivos"),
  GASTO_PERSONAL("gastoPersonal"),
  TOTAL_PASIVOS("totalPasivos"),
  TIPO_ZONA_RECIDENCIAL("tipoZonaRecidencial"),
  TELEFONO_RECIDENCIA("telefonoRecidencia"),
  BARRIO("barrio"),
  ESTRACTO_VIVIENDA("estractoVivienda"),
  CIUDAD_DONDE_TRABAJA("ciudadDondeTrabaja"),
  TELEFONO_OFICINA("telefonoOficina"),
  TIPO_CONTRIBUYENTE("tipo_contribuyente"),  // con guión bajo — igual al Excel
  TIPO_REFERENCIA("tipoReferencia"),
  NOMBRE_REFERENCIA("nombreReferencia"),
  RELACION_FILIAL("relacionFilial"),
  DIRECCION_REFERENCIA("direccionReferencia"),
  TELEFONO_REFERENCIA("telefonoReferencia"),
  CIUDAD_REFERENCIA("ciudadReferencia");

  private final String clave;
  private static final Map<DatosSolicitante, String> VALORES;

  static {
    String nombreHoja = DatosSolicitante.class.getSimpleName();
    Map<String, String> datosCrudos;
    try {
      datosCrudos = LeerDatosExcel.leerHoja(nombreHoja);
    } catch (Exception e) {
      throw new ExceptionInInitializerError(
          "Error al cargar la hoja '" + nombreHoja + "' del Excel: " + e.getMessage()
      );
    }

    Map<DatosSolicitante, String> temporal = new EnumMap<>(DatosSolicitante.class);
    for (DatosSolicitante dato : values()) {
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

  DatosSolicitante(String clave) { this.clave = clave; }

  public String getClave() { return clave; }

  public String valor() { return VALORES.get(this); }
}
