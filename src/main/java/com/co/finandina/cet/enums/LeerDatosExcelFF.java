package com.co.finandina.cet.enums;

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

/**
 * Lector del archivo DatosFF.xlsx — exclusivo para el flujo Radicación CET (FinanFast).
 * La estructura del Excel es la misma que data.xlsx:
 *   Fila 1 : encabezados (ignorados)
 *   Col A  : nombre de la variable
 *   Col B  : valor de la variable
 */
public class LeerDatosExcelFF {

  private static final String ARCHIVO_DATOS = "data/DatosFF.xlsx";

  private LeerDatosExcelFF() {}

  public static Map<String, String> leerHoja(String nombreHoja) {
    try (InputStream inputStream =
        LeerDatosExcelFF.class.getClassLoader().getResourceAsStream(ARCHIVO_DATOS)) {

      if (inputStream == null) {
        throw new RuntimeException("No se encontró el archivo Excel: " + ARCHIVO_DATOS);
      }

      Workbook libro = WorkbookFactory.create(inputStream);
      Sheet hoja = libro.getSheet(nombreHoja);

      if (hoja == null) {
        throw new RuntimeException(
            "No se encontró la hoja '" + nombreHoja + "' en " + ARCHIVO_DATOS);
      }

      Map<String, String> datos = new HashMap<>();
      Iterator<Row> filas = hoja.iterator();

      // Saltar encabezado
      if (filas.hasNext()) {
        filas.next();
      }

      DataFormatter fmt = new DataFormatter();
      while (filas.hasNext()) {
        Row fila = filas.next();
        Cell celdaClave = fila.getCell(0);
        Cell celdaValor = fila.getCell(1);

        if (celdaClave == null) continue;
        String clave = fmt.formatCellValue(celdaClave).trim();
        if (clave.isEmpty()) continue;

        String valor = celdaValor != null ? fmt.formatCellValue(celdaValor).trim() : "";
        datos.put(clave, valor);
      }

      libro.close();
      return datos;

    } catch (IOException e) {
      throw new RuntimeException("Error leyendo " + ARCHIVO_DATOS, e);
    }
  }
}
