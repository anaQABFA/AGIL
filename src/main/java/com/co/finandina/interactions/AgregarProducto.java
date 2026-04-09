package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosProducto;
import com.co.finandina.exceptions.SolicitanteNoDisponibleException;
import com.co.finandina.userinterfaces.MenuAgregarProducto;
import com.co.finandina.userinterfaces.PaginaNuevoCasoSolicitudCredito;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class AgregarProducto implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    String producto = DatosProducto.PRODUCTO.valor().trim();
    String subproducto = DatosProducto.SUBPRODUCTO.valor().trim();
    String evento = DatosProducto.EVENTO.valor().trim();

    //Click en boton Agregar Producto
    actor.attemptsTo(Scroll.to(PaginaNuevoCasoSolicitudCredito.BTN_ADICCIONAR_PRODUCTO));
    actor.attemptsTo(Click.on(PaginaNuevoCasoSolicitudCredito.BTN_ADICCIONAR_PRODUCTO));

    //Agregar producto y subProducto
    actor.attemptsTo(WaitUntil.the(MenuAgregarProducto.ENCABEZADO_AGREGAR_PRODUCTO, isVisible())
        .forNoMoreThan(30).seconds());
    switch (producto) {
      case "Crédito Vehículo":
        agregarCreditoVehiculo(actor, subproducto, evento);
        break;

      default:
        throw new IllegalArgumentException("Producto no soportado: " + producto);
    }


    //Guardar producto
    guardarProductoYValidarSolicitante(actor);
  }

  private <T extends Actor> void agregarCreditoVehiculo(T actor, String subproducto, String evento) {
    //Seleccionamos producto
    actor.attemptsTo(
        Click.on(MenuAgregarProducto.SELECT_PRODUCTO),
        WaitUntil.the(MenuAgregarProducto.OPCION_PRODUCTO_CREDITO_VEHICULO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuAgregarProducto.OPCION_PRODUCTO_CREDITO_VEHICULO)
    );
    //Funcion para seleccionar subproducto
    seleccionarSubproductoCreditoVehiculo(actor, subproducto);

    //Funcion para seleccionar Evento
    seleccionarEventoCreditoVehiculo(actor, evento);
  }

  private <T extends Actor> void seleccionarSubproductoCreditoVehiculo(T actor, String subproducto) {
    actor.attemptsTo(
        Click.on(MenuAgregarProducto.SELECT_SUBPRODUCTO)
    );

    switch (subproducto) {
      case "Crédito Vehículo":
        actor.attemptsTo(
            Click.on(MenuAgregarProducto.OPCION_SUBPRODUCTO_CREDITO_VEHICULO_CREDITO_VEHICULO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Subproducto no soportado para Crédito Vehículo: " + subproducto
        );
    }
  }

  private <T extends Actor> void seleccionarEventoCreditoVehiculo(T actor, String evento) {
    actor.attemptsTo(
        Click.on(MenuAgregarProducto.SELECT_CREDITO_VEHICULO_EVENTO)
    );

    switch (evento) {
      case "Ninguno":
        actor.attemptsTo(
            Click.on(MenuAgregarProducto.OPCION_CREDITO_VEHICULO_EVENTO_NINGUNO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Evento no soportado para Crédito Vehículo: " + evento
        );
    }
  }

  private <T extends Actor> void guardarProductoYValidarSolicitante(T actor) {
    actor.attemptsTo(
        Click.on(MenuAgregarProducto.BTN_GUARDAR_PRODUCTO)
    );

    try {
      actor.attemptsTo(
          WaitUntil.the(PaginaNuevoCasoSolicitudCredito.ENCABAZADO_SOLICITANTE, isVisible())
              .forNoMoreThan(30).seconds()
      );
    } catch (Exception e) {
      throw new SolicitanteNoDisponibleException(
          "Después de agregar el producto no apareció el campo o encabezado de solicitante. "
              + "La automatización se da por terminada debido a un posible error de entorno o de aplicación.",
          e
      );
    }
  }

  public static AgregarProducto enPagina() {
    return Tasks.instrumented(AgregarProducto.class);
  }
}
