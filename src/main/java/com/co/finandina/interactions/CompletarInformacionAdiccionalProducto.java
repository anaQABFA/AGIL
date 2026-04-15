package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosProducto;
import com.co.finandina.userinterfaces.MenuEditarProducto;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.utils.Espera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class CompletarInformacionAdiccionalProducto implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    String plazo = DatosProducto.PLAZO.valor().trim();
    String origenCompra = DatosProducto.ORIGEN_COMPRA.valor().trim();
    String departamento = DatosProducto.DEPARTAMENTO.valor().trim();
    String ciudad = DatosProducto.CIUDAD.valor().trim();
    String concesionario = DatosProducto.CONCESIONARIO.valor().trim();
    String facecolda = DatosProducto.FACECOLDA.valor().trim();
    String modelo = DatosProducto.MODELO.valor().trim();
    String montoCuotaInicial = DatosProducto.MONTO_CUOTA_INICIAL.valor().trim();
    String tipoLineaVehiculo = DatosProducto.TIPO_LINEA_VEHICULO.valor().trim();
    String planVehiculo = DatosProducto.PLAN_VEHICULO.valor().trim();
    String diaPagoCredito = DatosProducto.DIA_PAGO_CREDITO.valor().trim();

    irAInformacionAdiccionalProducto(actor);
    validarMenuEditarProducto(actor);
    ingresarPlazo(actor, plazo);
    seleccionarOrigenCompra(actor, origenCompra);
    seleccionarDepartamento(actor, departamento);
    seleccionarCiudad(actor, ciudad);
    seleccionarConcesionario(actor, concesionario);
    agregarFacecolda(actor, facecolda);
    ingresarModelo(actor, modelo);
    ingresarMontoCuotaInicia(actor, montoCuotaInicial);
    seleccionarNoVehiculoCarga(actor);
    calcularGarantia(actor);
    seleccionarTipoLineaVehiculo(actor, tipoLineaVehiculo);
    seleccionarPlanVehiculo(actor, planVehiculo);
    seleccionarDiaPagoCredito(actor, diaPagoCredito);
    guardarProducto(actor);
    validarRegresoPaginaCompletarInformacion(actor);
    marcarContinuarSolicitEnCurso(actor);
  }

  private <T extends Actor> void irAInformacionAdiccionalProducto(T actor) {
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_PRODUCTO, isVisible())
            .forNoMoreThan(30).seconds(),
        Click.on(PaginaCompletarInformacionSolicitud.FILA_INFORMACION_Producto),
        Click.on(PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_PRODUCTO)
    );
  }

  private <T extends Actor> void validarMenuEditarProducto(T actor) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.ENCABEZADO_EDITAR_PRODUCTO, isVisible())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.BTN_MAXIMIZAR_MENU_EDITAR_PRODUCTO),
        WaitUntil.the(MenuEditarProducto.TXT_PLAZO, isVisible())
            .forNoMoreThan(30).seconds()
    );
  }

  private <T extends Actor> void ingresarPlazo(T actor, String plazo) {
    actor.attemptsTo(
        Enter.theValue(plazo)
            .into(MenuEditarProducto.TXT_PLAZO)
    );
  }

  private <T extends Actor> void seleccionarOrigenCompra(T actor, String origenCompra) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_ORIGEN_COMPRA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_ORIGEN_COMPRA)
    );

    switch (origenCompra) {
      case "Concesionario":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_CONCESIONARIO_ORIGEN_COMPRA)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Origen de compra no soportado para producto: " + origenCompra
        );
    }
  }

  private <T extends Actor> void seleccionarDepartamento(T actor, String departamento) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_DEPARTAMENTO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_DEPARTAMENTO)
    );

    switch (departamento) {
      case "Bogota":
      case "Bogotá":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_BOGOTA_DEPARTAMENTO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Departamento no soportado para producto: " + departamento
        );
    }
  }

  private <T extends Actor> void seleccionarCiudad(T actor, String ciudad) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_CIUDAD, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_CIUDAD)
    );

    switch (ciudad) {
      case "Bogota":
      case "Bogotá":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_BOGOTA_CIUDAD)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Ciudad no soportada para producto: " + ciudad
        );
    }
  }

  private <T extends Actor> void seleccionarConcesionario(T actor, String concesionario) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_CONCESIONARIO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_CONCESIONARIO)
    );

    switch (concesionario) {
      case "AG OMEGA SAS":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_AG_OMEGA_SAS_CONCESIONARIO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Concesionario no soportado para producto: " + concesionario
        );
    }
  }

  private <T extends Actor> void agregarFacecolda(T actor, String facecolda) {
    actor.attemptsTo(
        Click.on(MenuEditarProducto.BTN_BUSCAR_FACECOLDA),
        WaitUntil.the(MenuEditarProducto.TXT_REFERENCIA_FACECOLDA, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(facecolda)
            .into(MenuEditarProducto.TXT_REFERENCIA_FACECOLDA),
        Click.on(MenuEditarProducto.BOTON_BUSCAR_REFERENCIA_FACECOLDA),
        WaitUntil.the(MenuEditarProducto.FILA_FACECFOLDA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.FILA_FACECFOLDA)
    );
  }

  private <T extends Actor> void ingresarModelo(T actor, String modelo) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.TXT_MODELO, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(modelo)
            .into(MenuEditarProducto.TXT_MODELO)
    );
  }

  private <T extends Actor> void ingresarMontoCuotaInicia(T actor, String monto) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.TXT_MONTO_CUOTA_INICIAL, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(monto)
            .into(MenuEditarProducto.TXT_MONTO_CUOTA_INICIAL)
    );
  }

  private <T extends Actor> void seleccionarNoVehiculoCarga(T actor) {
    actor.attemptsTo(
        Click.on(MenuEditarProducto.SELECTOR_PLAN_VEHICULO),
        WaitUntil.the(MenuEditarProducto.OPCION_VACIA_PLAN_VEHICULO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.OPCION_VACIA_PLAN_VEHICULO)
    );
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.RADIOBUTTON_NO_VEHICULO_CARGA, isVisible())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.RADIOBUTTON_NO_VEHICULO_CARGA)
    );
  }

  private <T extends Actor> void calcularGarantia(T actor) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.BTN_CALCULAR_GARANTIA, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.BTN_CALCULAR_GARANTIA)
    );
  }

  private <T extends Actor> void seleccionarTipoLineaVehiculo(T actor, String tipoLineaVehiculo) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_TIPO_LINEA_VEHICULO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_TIPO_LINEA_VEHICULO)
    );

    switch (tipoLineaVehiculo) {
      case "Vehículo eléctrico":
      case "Vehiculo electrico":
      case "Vehículo electrico":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_VEHICULO_ELECTRICO_TIPO_LINEA_VEHICULO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Tipo de línea de vehículo no soportado para producto: " + tipoLineaVehiculo
        );
    }
  }

  private <T extends Actor> void seleccionarPlanVehiculo(T actor, String planVehiculo) {
    actor.attemptsTo(
        Click.on(MenuEditarProducto.SELECTOR_PLAN_VEHICULO),
        WaitUntil.the(MenuEditarProducto.OPCION_VACIA_PLAN_VEHICULO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.OPCION_VACIA_PLAN_VEHICULO)
    );
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_PLAN_VEHICULO, isClickable())
            .forNoMoreThan(30).seconds(),
        Scroll.to(MenuEditarProducto.SELECTOR_PLAN_VEHICULO),
        Click.on(MenuEditarProducto.SELECTOR_PLAN_VEHICULO)
    );

    switch (planVehiculo) {
      case "Tradicional":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_TRADICIONAL_PLAN_VEHICULO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Plan vehículo no soportado para producto: " + planVehiculo
        );
    }
  }

  private <T extends Actor> void seleccionarDiaPagoCredito(T actor, String diaPagoCredito) {
    actor.attemptsTo(
        WaitUntil.the(MenuEditarProducto.SELECTOR_DIA_PAGO_CREDITO, isClickable())
            .forNoMoreThan(30).seconds(),
        Click.on(MenuEditarProducto.SELECTOR_DIA_PAGO_CREDITO)
    );

    switch (diaPagoCredito) {
      case "5 de cada mes":
        actor.attemptsTo(
            Click.on(MenuEditarProducto.OPCION_5_CADA_MES_DIA_PAGO_CREDITO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Día de pago del crédito no soportado para producto: " + diaPagoCredito
        );
    }
  }

  private <T extends Actor> void guardarProducto(T actor) {
    actor.attemptsTo(
        Click.on(MenuEditarProducto.BTN_GUARDAR)
    );
  }

  private <T extends Actor> void validarRegresoPaginaCompletarInformacion(T actor) {
    actor.attemptsTo(
        WaitUntil.the(PaginaCompletarInformacionSolicitud.BTN_EDITAR_INFORMACION_PRODUCTO, isVisible())
            .forNoMoreThan(30).seconds()
    );
  }

  private <T extends Actor> void marcarContinuarSolicitEnCurso(T actor) {
    Espera.unSegundo();
    actor.attemptsTo(
        Click.on(PaginaCompletarInformacionSolicitud.Encabezado_SOLICITUD_CURSO),
        WaitUntil.the(PaginaCompletarInformacionSolicitud.RADIOBUTTON_SI_SOLICITUD_CURSO, isVisible())
            .forNoMoreThan(30).seconds(),
        Scroll.to(PaginaCompletarInformacionSolicitud.RADIOBUTTON_SI_SOLICITUD_CURSO),
        Click.on(PaginaCompletarInformacionSolicitud.RADIOBUTTON_SI_SOLICITUD_CURSO)
    );
  }

  public static CompletarInformacionAdiccionalProducto enPagina() {
    return Tasks.instrumented(CompletarInformacionAdiccionalProducto.class);
  }
}