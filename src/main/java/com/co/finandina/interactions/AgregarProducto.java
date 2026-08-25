package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosProducto;
import com.co.finandina.exceptions.SolicitanteNoDisponibleException;
import com.co.finandina.userinterfaces.MenuAgregarProducto;
import com.co.finandina.userinterfaces.PaginaNuevoCasoSolicitudCredito;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class AgregarProducto implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    String producto    = DatosProducto.PRODUCTO.valor().trim();
    String subproducto = DatosProducto.SUBPRODUCTO.valor().trim();
    String evento      = DatosProducto.EVENTO.valor().trim();

    // Abrir el menú de agregar producto
    actor.attemptsTo(Scroll.to(PaginaNuevoCasoSolicitudCredito.BTN_ADICCIONAR_PRODUCTO));
    Espera.clickConReintento(actor, PaginaNuevoCasoSolicitudCredito.BTN_ADICCIONAR_PRODUCTO);
    actor.attemptsTo(
        WaitUntil.the(MenuAgregarProducto.ENCABEZADO_AGREGAR_PRODUCTO, isVisible())
            .forNoMoreThan(30).seconds()
    );

    seleccionarProducto(actor, producto);

    // ── Pausa crítica ─────────────────────────────────────────────────────────
    // Bizagi re-renderiza el formulario tras seleccionar el producto.
    // Esperar que el subproducto exista en el DOM antes de intentar resolverlo.
    Espera.esperarElementoEstable(actor, MenuAgregarProducto.SELECT_SUBPRODUCTO, 15);

    seleccionarSubproducto(actor, subproducto);

    // Pausa tras subproducto — Bizagi puede re-renderizar el selector de evento
    Espera.esperarElementoEstable(actor, MenuAgregarProducto.SELECT_CREDITO_VEHICULO_EVENTO, 10);

    seleccionarEvento(actor, evento);
    guardarProductoYValidarSolicitante(actor);
  }

  // ── Producto ──────────────────────────────────────────────────────────────────
  private <T extends Actor> void seleccionarProducto(T actor, String producto) {
    Espera.esperarElementoEstable(actor, MenuAgregarProducto.SELECT_PRODUCTO, 15);
    Espera.clickConReintento(actor, MenuAgregarProducto.SELECT_PRODUCTO);

    if (esCreditoVehiculo(producto)) {
      Espera.esperarElementoEstable(actor, MenuAgregarProducto.OPCION_PRODUCTO_CREDITO_VEHICULO, 15);
      Espera.clickConReintento(actor, MenuAgregarProducto.OPCION_PRODUCTO_CREDITO_VEHICULO);
    } else {
      throw new IllegalArgumentException(
          "Producto no soportado: '" + producto + "'. Aceptados: 'Crédito Vehículo'.");
    }
  }

  // ── Subproducto ───────────────────────────────────────────────────────────────
  private <T extends Actor> void seleccionarSubproducto(T actor, String subproducto) {
    Espera.clickConReintento(actor, MenuAgregarProducto.SELECT_SUBPRODUCTO);

    if (esCreditoVehiculo(subproducto)) {
      Espera.esperarElementoEstable(
          actor, MenuAgregarProducto.OPCION_SUBPRODUCTO_CREDITO_VEHICULO_CREDITO_VEHICULO, 15);
      Espera.clickConReintento(
          actor, MenuAgregarProducto.OPCION_SUBPRODUCTO_CREDITO_VEHICULO_CREDITO_VEHICULO);
    } else {
      throw new IllegalArgumentException(
          "Subproducto no soportado: '" + subproducto + "'.");
    }
  }

  // ── Evento ────────────────────────────────────────────────────────────────────
  private <T extends Actor> void seleccionarEvento(T actor, String evento) {
    Espera.clickConReintento(actor, MenuAgregarProducto.SELECT_CREDITO_VEHICULO_EVENTO);

    String norm = evento.toLowerCase().trim();
    if (norm.equals("ninguno") || norm.isEmpty()) {
      Espera.esperarElementoEstable(
          actor, MenuAgregarProducto.OPCION_CREDITO_VEHICULO_EVENTO_NINGUNO, 10);
      Espera.clickConReintento(actor, MenuAgregarProducto.OPCION_CREDITO_VEHICULO_EVENTO_NINGUNO);
    } else {
      throw new IllegalArgumentException(
          "Evento no soportado: '" + evento + "'. Aceptado: 'Ninguno'.");
    }
  }

  // ── Guardar ───────────────────────────────────────────────────────────────────
  private <T extends Actor> void guardarProductoYValidarSolicitante(T actor) {
    Espera.clickConReintento(actor, MenuAgregarProducto.BTN_GUARDAR_PRODUCTO);
    try {
      actor.attemptsTo(
          WaitUntil.the(PaginaNuevoCasoSolicitudCredito.ENCABAZADO_SOLICITANTE, isVisible())
              .forNoMoreThan(30).seconds()
      );
    } catch (Exception e) {
      throw new SolicitanteNoDisponibleException(
          "Después de agregar el producto no apareció el campo de solicitante.", e);
    }
  }

  private boolean esCreditoVehiculo(String valor) {
    if (valor == null) return false;
    String n = valor.toLowerCase()
        .replace("é","e").replace("á","a").replace("ó","o")
        .replace("í","i").replace("ú","u").trim();
    return n.equals("credito vehiculo");
  }

  public static AgregarProducto enPagina() {
    return Tasks.instrumented(AgregarProducto.class);
  }
}
