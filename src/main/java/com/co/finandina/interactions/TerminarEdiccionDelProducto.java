package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosProducto;
import com.co.finandina.userinterfaces.MenuEditarProducto;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.utils.Espera;
import java.util.List;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class TerminarEdiccionDelProducto implements Task {

    @Override
  public <T extends Actor> void performAs(T actor) {
    validarQueExistanProductos(actor);

    int cantidadProductos = PaginaCompletarInformacionSolicitud.CELDAS_INFORMACION_PRODUCTOS
        .resolveAllFor(actor).size();

    for (int i = 0; i < cantidadProductos; i++) {
      editarProductoPorIndice(actor, i);
      if (i == 0) {
        ejecutarFlujoPrimerProducto(actor);
      } else if (i == 1) {
        ejecutarFlujoSegundoProducto(actor);
      } else {
        ejecutarFlujoTercerProducto(actor);
      }
    }

    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue("ok").into(PaginaCompletarInformacionSolicitud.TXT_TRAZABILIDAD)
    );
  }


  private <T extends Actor> void validarQueExistanProductos(T actor) {
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.CELDAS_INFORMACION_PRODUCTOS, isVisible())
            .forNoMoreThan(30).seconds()
    );
    int cant = PaginaCompletarInformacionSolicitud.CELDAS_INFORMACION_PRODUCTOS
        .resolveAllFor(actor).size();
    if (cant == 0) {
      throw new IllegalStateException("No se encontraron productos en la tabla de productos ofrecidos.");
    }
  }

  
  private <T extends Actor> void editarProductoPorIndice(T actor, int indice) {
    List<WebElementFacade> filasProductos = PaginaCompletarInformacionSolicitud.CELDAS_INFORMACION_PRODUCTOS
        .resolveAllFor(actor);

    if (indice < 0 || indice >= filasProductos.size()) {
      throw new IllegalArgumentException(
          "No existe una fila de producto para el índice: " + indice
      );
    }

    if (!filasProductos.get(indice).isVisible()) {
      throw new IllegalStateException(
          "La fila del producto en la posición " + (indice + 1) + " no está visible."
      );
    }

    // Click con reintento — Bizagi puede re-renderizar la tabla entre la resolución y el click
    org.openqa.selenium.StaleElementReferenceException lastStale = null;
    for (int reintento = 0; reintento < 5; reintento++) {
      try {
        if (reintento > 0) {
          try { Thread.sleep(800); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
        }
        java.util.List<net.serenitybdd.core.pages.WebElementFacade> filas =
            PaginaCompletarInformacionSolicitud.CELDAS_INFORMACION_PRODUCTOS.resolveAllFor(actor);
        if (indice < filas.size()) {
          filas.get(indice).click();
          lastStale = null;
          break;
        }
      } catch (org.openqa.selenium.StaleElementReferenceException e) {
        lastStale = e;
      }
    }
    if (lastStale != null) {
      throw new IllegalStateException(
          "La fila del producto en posición " + (indice + 1) + " seguía stale tras 5 reintentos.",
          lastStale
      );
    }

    Espera.clickConReintento(actor, PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_PRODUCTOS_OFRECIDOS);
  }

  private <T extends Actor> void ejecutarFlujoPrimerProducto(T actor) {
    String departamentoCirculacion = DatosProducto.DEPARTAMENTO_CIRCULACION.valor().trim();
    String ciudadCirculacion = DatosProducto.CIUDAD_CIRCULACION.valor().trim();

    // Primer flujo - Crédito Vehículo

    // Esperar que aparezca el radiobutton "Sí" para aceptar producto y seleccionarlo
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.RADIOBUTTON_SI_ACEPTAR_PRODUCTO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.RADIOBUTTON_SI_ACEPTAR_PRODUCTO)
    );

    // Seleccionar "No" en incluye GPS
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.RADIOBUTTON_NO_INCLUYE_GPS, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.RADIOBUTTON_NO_INCLUYE_GPS)
    );

    // Seleccionar departamento de circulación
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_DEPARTAMENTO_CIRCULACION, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_DEPARTAMENTO_CIRCULACION)
    );

    switch (departamentoCirculacion) {
      case "Cundinamarca":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_CUNDINAMARCA_DEPARTAMENTO_CIRCULACION)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Departamento de circulación no soportado para producto: " + departamentoCirculacion
        );
    }

    // Seleccionar ciudad de circulación
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_CIUDAD_CIRCULACION, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_CIUDAD_CIRCULACION)
    );

    switch (ciudadCirculacion) {
      case "CHIA":
      case "Chia":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_CHIA_CIUDAD_CIRCULACION)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Ciudad de circulación no soportada para producto: " + ciudadCirculacion
        );
    }

    //Recalcular cuota
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.BTN_RECALCUAL_CUOTA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.BTN_RECALCUAL_CUOTA)
    );
    Espera.unSegundo();

    // Generar documentos y validar que al menos uno se genere correctamente
    actor.attemptsTo(
        GenerarDocumentosYValidar.enPagina()
    );

    // Guardar producto
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.BTN_GUARDAR, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.BTN_GUARDAR)
    );

    //validar que se vuelvan a mostrar los productos
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.CELDAS_INFORMACION_PRODUCTOS, isVisible())
            .forNoMoreThan(30).seconds()
    );
  }

  private <T extends Actor> void ejecutarFlujoSegundoProducto(T actor) {
    String fechaCorte = DatosProducto.FECHA_CORTE.valor().trim();
    String periodoCuotaManejo = DatosProducto.PERIODO_CUOTA_MANEJO.valor().trim();
    String lugarEntrega = DatosProducto.LUGAR_ENTREGA.valor().trim();
    String valorCuotaManejo = DatosProducto.VALOR_CUOTA_MANEJO.valor().trim();

    // Segundo flujo - Tarjeta de crédito

    // Seleccionar fecha de corte
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_FECHA_CORTE, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_FECHA_CORTE)
    );

    switch (fechaCorte) {
      case "Grupo de liquidacion dia 2":
      case "Grupo de liquidación día 2":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_GRUPO_LIQUIDACION_FECHA_CORTE)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Fecha de corte no soportada para producto: " + fechaCorte
        );
    }

    // Seleccionar periodo cuota de manejo
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_PERIODO_CUOTA_MANEJO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_PERIODO_CUOTA_MANEJO)
    );

    switch (periodoCuotaManejo) {
      case "Mensual":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_MENSUAL_PERIODO_CUOTA_MANEJO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Periodo de cuota de manejo no soportado para producto: " + periodoCuotaManejo
        );
    }

    // Seleccionar lugar de entrega
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_LUGAR_ENTREGA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_LUGAR_ENTREGA)
    );

    switch (lugarEntrega) {
      case "Direccion de residencia":
      case "Dirección de residencia":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_DIRECCION_RECIDENCIA_LUGAR_ENTREGA)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Lugar de entrega no soportado para producto: " + lugarEntrega
        );
    }

    // Ingresar valor cuota de manejo
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.TXT_VALOR_CUOTA_MANEJO, isClickable())
            .forNoMoreThan(30).seconds()
    );
    MenuEditarProducto.TXT_VALOR_CUOTA_MANEJO.resolveFor(actor).clear();
    actor.attemptsTo(
        net.serenitybdd.screenplay.actions.Enter.theValue(valorCuotaManejo)
            .into(MenuEditarProducto.TXT_VALOR_CUOTA_MANEJO)
    );

    // Generar documentos y validar
    actor.attemptsTo(
        GenerarDocumentosYValidar.enPagina()
    );

    // Guardar producto
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.BTN_GUARDAR, isClickable())
                .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.BTN_GUARDAR)
    );

    // Validar que vuelvan a mostrarse los productos
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.CELDAS_INFORMACION_PRODUCTOS, isVisible())
            .forNoMoreThan(30).seconds()
    );
  }

  private <T extends Actor> void ejecutarFlujoTercerProducto(T actor) {
    String fechaCorte = DatosProducto.FECHA_CORTE.valor().trim();

    // Segundo flujo - Tarjeta de crédito

    // Seleccionar fecha de corte
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_FECHA_CORTE, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_FECHA_CORTE)
    );

    switch (fechaCorte) {
      case "Grupo de liquidacion dia 2":
      case "Grupo de liquidación día 2":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_GRUPO_LIQUIDACION_FECHA_CORTE)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Fecha de corte no soportada para producto: " + fechaCorte
        );
    }

    // Guardar producto
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.BTN_GUARDAR, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.BTN_GUARDAR)
    );

    // Validar que vuelvan a mostrarse los productos
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.CELDAS_INFORMACION_PRODUCTOS, isVisible())
            .forNoMoreThan(30).seconds()
    );
  }

  public static TerminarEdiccionDelProducto enPagina() {
    return Tasks.instrumented(TerminarEdiccionDelProducto.class);
  }
}