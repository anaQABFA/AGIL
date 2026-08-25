package com.co.finandina.cet.enums;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/**
 * Datos del solicitante leídos desde DatosFF.xlsx → hoja "DatosSolicitante".
 */
public enum DatosSolicitanteFF {

  TIPO_DOCUMENTO("Tipo Identificación Búsqueda"),
  NUMERO_DOCUMENTO("numeroDocumento"),
  TIPO_PARTICIPANTE("tipoParticipante"),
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
  NACIONALIDAD("nacionalidad"),
  CIUDAD_EXPEDICION_DOCUMENTO("ciudadExpedicionDocumento"),
  DEPARTAMENTO_RECIDENCIA("departamentoResidencia"),
  CIUDAD_RECIDENCIA("ciudadResidencia"),
  FECHA_ANTIGUEDAD_DOMICILIO("fechaAntiguedadDomicilio"),
  TIPO_VIVIENDA("tipoVivienda"),
  VEREDA("vereda"),
  TIPO_CONTRATO("tipoContrato"),
  FECHA_INICIO_ACTIVIDAD("fechaInicioActividad"),
  FECHA_INGRESO_TRABAJO_ACTUAL("fechaIngresoTrabajoActual"),
  FECHA_INGRESO_TRABAJO_ANTERIOR("fechaingresoTrabajoAnterior"),
  FECHA_FINALIZACION_TRABAJO_ANTERIOR("FechaFinalizacionTrabajoAnterior"),
  EMPLEADOR_ANTERIOR("EmpleadorAnterior"),
  TIPO_PROFESION("tipoProfesion"),
  TIPO_OCUPACION("tipoOcupacion"),
  TIPO_CIIU("tipoCiiu"),
  TIPO_SECTOR_ECONOMICO("tipoSectorEconomico"),
  TOTAL_ACTIVOS("totalActivo"),
  GASTO_PERSONAL("gastoPersonal"),
  TOTAL_PASIVOS("totalPasivo"),
  TIPO_ZONA_RECIDENCIAL("tipoZonaRecidencial"),
  TELEFONO_RECIDENCIA("telefonoRecidencia"),
  BARRIO("barrio"),
  ESTRACTO_VIVIENDA("estractoVivienda"),
  CIUDAD_DONDE_TRABAJA("ciudadDondeTrabaja"),
  TELEFONO_OFICINA("telefonoOficina"),
  TIPO_CONTRIBUYENTE("tipo_contribuyente"),
  TIPO_REFERENCIA("tipoReferencia"),
  NOMBRE_REFERENCIA("nombreReferencia"),
  RELACION_FILIAL("relacionFilial"),
  DIRECCION_REFERENCIA("direccionReferencia"),
  TELEFONO_REFERENCIA("telefonoReferencia"),
  CIUDAD_REFERENCIA("ciudadReferencia"),
  TIENE_CODIGO_ALIADO("¿Tienes Código Aliado Referido?"),
  DECISION_REGISTRAR("Decisión Registrar Solicitud"),
  TIENE_SEGUNDO_NOMBRE("Tiene Segundo Nombre"),
  TIENE_SEGUNDO_APELLIDO("Tiene Segundo Apellido"),
  SEGUNDO_NOMBRE("Segundo Nombre"),
  SEGUNDO_APELLIDO("Segundo apellido"),
  PRIMER_NOMBRE("Primer Nombre"),
  NIT("NIT"),
  DECLARA_RENTA("Declara Renta"),

  // ── Claves agregadas para completar el modal Editar Participantes (CET) ──
  NIVEL_EDUCATIVO("Nivel educativo"),
  EMPLEADOR_ACTUAL("Empleador Actual"),
  NIT_EMPRESA_PAGADORA("NIT Empresa Pagadora"),
  OTROS_INGRESOS("Otros Ingresos"),
  INGRESO_VARIABLE("Ingreso Variable"),
  DESCUENTOS_DE_LEY("Descuentos de Ley"),
  DETALLE_OTROS_INGRESOS("Detalle de Otros Ingresos");

  private final String clave;
  private static final Map<DatosSolicitanteFF, String> VALORES;

  static {
    String nombreHoja = "DatosSolicitante";
    Map<String, String> datosCrudos;
    try {
      datosCrudos = LeerDatosExcelFF.leerHoja(nombreHoja);
    } catch (Exception e) {
      throw new ExceptionInInitializerError(
          "Error al cargar la hoja '" + nombreHoja + "' del DatosFF.xlsx: " + e.getMessage());
    }

    Map<DatosSolicitanteFF, String> temporal = new EnumMap<>(DatosSolicitanteFF.class);
    for (DatosSolicitanteFF dato : values()) {
      String valor = datosCrudos.get(dato.clave);
      if (valor == null) {
        throw new ExceptionInInitializerError(
            "No se encontró la clave '" + dato.clave + "' en la hoja '" + nombreHoja + "'.");
      }
      temporal.put(dato, valor);
    }
    VALORES = Collections.unmodifiableMap(temporal);
  }

  DatosSolicitanteFF(String clave) { this.clave = clave; }

  public String getClave() { return clave; }

  public String valor() { return VALORES.get(this); }
}
