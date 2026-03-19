package com.co.finandina.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class LeerDatosExcel {

  // Ruta dentro de src/test/resources
  private static final String ARCHIVO_DATOS = "data/data.xlsx";

  /**
   * Lee una hoja del archivo Excel y devuelve un mapa <variable, valor>.
   * Se asume el formato:
   *  Fila 1: encabezados (se ignora)
   *  Columna A: nombre de la variable
   *  Columna B: valor de la variable
   */
  public static Map<String, String> leerHoja(String nombreHoja) {
    try (InputStream inputStream =
        LeerDatosExcel.class.getClassLoader().getResourceAsStream(ARCHIVO_DATOS)) {

      if (inputStream == null) {
        throw new RuntimeException("No se encontró el archivo Excel: " + ARCHIVO_DATOS);
      }

      Workbook libro = WorkbookFactory.create(inputStream);
      Sheet hoja = libro.getSheet(nombreHoja);

      if (hoja == null) {
        throw new RuntimeException("No se encontró la hoja: " + nombreHoja);
      }

      Map<String, String> datos = new HashMap<>();

      Iterator<Row> filas = hoja.iterator();

      // Si hay encabezado, lo saltamos
      if (filas.hasNext()) {
        filas.next();
      }

      while (filas.hasNext()) {
        Row fila = filas.next();
        Cell celdaClave = fila.getCell(0); // columna A
        Cell celdaValor = fila.getCell(1); // columna B

        if (celdaClave == null) {
          continue;
        }

        String clave = obtenerValorComoTexto(celdaClave).trim();
        if (clave.isEmpty()) {
          continue;
        }

        String valor = "";
        if (celdaValor != null) {
          valor = obtenerValorComoTexto(celdaValor).trim();
        }

        datos.put(clave, valor);
      }

      libro.close();
      return datos;

    } catch (IOException e) {
      throw new RuntimeException("Error leyendo el archivo de datos Excel", e);
    }
  }

  private static String obtenerValorComoTexto(Cell celda) {
    DataFormatter formateador = new DataFormatter();
    return formateador.formatCellValue(celda);
  }
}