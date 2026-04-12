package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.VariablesDeSesion;
import com.co.finandina.exceptions.CompletarInformacionSolicitudNoDisponibleException;
import com.co.finandina.userinterfaces.PaginaBandejaEntrada;
import com.co.finandina.userinterfaces.PaginaCompletarInformacionSolicitud;
import com.co.finandina.userinterfaces.PaginaPrincipal;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

public class IrACompletarInformacionBandejaEntrada implements Task {

  private static final long TIEMPO_MAXIMO_ESPERA_MILLIS = 5 * 60 * 1000;
  private static final int TIEMPO_ENTRE_REINTENTOS_MILLIS = 10 * 1000;

  private final Target estadoObjetivo;
  private final String nombreEstado;

  public IrACompletarInformacionBandejaEntrada(Target estadoObjetivo, String nombreEstado) {
    this.estadoObjetivo = estadoObjetivo;
    this.nombreEstado = nombreEstado;
  }

  @Override
  public <T extends Actor> void performAs(T actor) {

    // Ir a Bandeja de entrada
    actor.attemptsTo(
        Click.on(PaginaPrincipal.BTN_BANDEJA_ENTRADA)
    );

    // Esperar que cargue la bandeja
    actor.attemptsTo(
        WaitUntil.the(PaginaBandejaEntrada.CONTENEDOR_BANDEJA_ENTRADA, isVisible())
            .forNoMoreThan(30).seconds()
    );

    // Obtener numero de solicitud desde sesion
    String numeroSolicitud = Serenity.sessionVariableCalled(
        VariablesDeSesion.NUMERO_SOLICITUD.getTexto()
    );

    if (numeroSolicitud == null || numeroSolicitud.isBlank()) {
      throw new IllegalStateException(
          "No se encontró en sesión el número de solicitud para continuar con el flujo."
      );
    }

    long tiempoInicio = System.currentTimeMillis();

    while (System.currentTimeMillis() - tiempoInicio < TIEMPO_MAXIMO_ESPERA_MILLIS) {

      // Filtrar numero de solicitud
      actor.attemptsTo(
          Enter.theValue(numeroSolicitud).into(PaginaPrincipal.TXT_BUSCAR),
          Enter.keyValues(Keys.ENTER).into(PaginaPrincipal.TXT_BUSCAR)
      );

      // Validar que se haya filtrado el numero de solicitud
      actor.attemptsTo(
          WaitUntil.the(
                  PaginaBandejaEntrada.CONTENEDOR_NUMERO_SOLICITUD.of(numeroSolicitud),
                  isVisible()
              )
              .forNoMoreThan(30).seconds()
      );

      // Validar si el estado objetivo es visible
      boolean estadoVisible = estadoObjetivo
          .resolveAllFor(actor)
          .stream()
          .anyMatch(elemento -> elemento.isVisible());

      if (estadoVisible) {
        actor.attemptsTo(
            Click.on(estadoObjetivo)
        );

        // Validar que cargue la pagina de completar informacion solicitud
        actor.attemptsTo(
            WaitUntil.the(
                    PaginaCompletarInformacionSolicitud.ENCABEZADO_INFORMACION_BASICA,
                    isVisible()
                )
                .forNoMoreThan(30).seconds()
        );
        return;
      }

      esperarAntesDelSiguienteIntento();
    }

    throw CompletarInformacionSolicitudNoDisponibleException.conMensaje(
        "Se finaliza la automatización porque no se mostró el estado "
            + nombreEstado
            + " en un tiempo máximo de 5 minutos."
    );
  }

  private void esperarAntesDelSiguienteIntento() {
    try {
      Thread.sleep(TIEMPO_ENTRE_REINTENTOS_MILLIS);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new RuntimeException("La espera entre reintentos fue interrumpida.", e);
    }
  }

  public static IrACompletarInformacionBandejaEntrada complementarInformacionSolicitud() {
    return Tasks.instrumented(
        IrACompletarInformacionBandejaEntrada.class,
        PaginaBandejaEntrada.TXT_COMPLEMENTAR_INFORMACION_SOLICITUD,
        "Complementar información solicitud"
    );
  }

  public static IrACompletarInformacionBandejaEntrada completarInformacionAdicional() {
    return Tasks.instrumented(
        IrACompletarInformacionBandejaEntrada.class,
        PaginaBandejaEntrada.TXT_COMPLETAR_INFORMACION_ADICIONAL,
        "Completar información adicional"
    );
  }
}