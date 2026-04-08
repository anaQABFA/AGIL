package com.co.finandina.interactions;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.co.finandina.enums.DatosSolicitante;
import com.co.finandina.enums.VariablesDeSesion;
import com.co.finandina.exceptions.SolicitanteNoDisponibleException;
import com.co.finandina.userinterfaces.Menu_Producto;
import com.co.finandina.userinterfaces.Menu_Solicitante;
import com.co.finandina.userinterfaces.PaginaNuevoCasoSolicitudCredito;
import com.co.finandina.utils.Espera;
import java.nio.file.Path;
import java.nio.file.Paths;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actions.Upload;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

public class AgregarSolicitante implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    String tipoDocumento = DatosSolicitante.TIPO_DOCUMENTO.valor().trim();
    String numeroDocumento = DatosSolicitante.NUMERO_DOCUMENTO.valor().trim();
    String primerApellido = DatosSolicitante.PRIMER_APELLIDO.valor().trim();
    String actividadEconomica = DatosSolicitante.ACTIVIDAD_ECONOMICA.valor().trim();
    String telefono = DatosSolicitante.TELEFONO.valor().trim();
    String correoElectronico = DatosSolicitante.CORREO_ELECTRONICO.valor().trim();
    String ingresosBasicos = DatosSolicitante.INGRESOS_BASICOS.valor().trim();
    String fechaNacimiento = DatosSolicitante.FECHA_NACIMIENTO.valor().trim();
    String fechaExpedicion = DatosSolicitante.FECHA_EXPEDICION.valor().trim();

    abrirMenuSolicitante(actor);
    //Seleccionar no en soporte digital
    actor.attemptsTo(
        Click.on(Menu_Solicitante.RADIOBUTTON_NO_SOPORTE_DIGITAL_SOLICITANTE)
    );

    seleccionarTipoDocumento(actor, tipoDocumento);
    ingresarDatosBasicos(actor, numeroDocumento, primerApellido, telefono, correoElectronico,
        ingresosBasicos, fechaNacimiento, fechaExpedicion);
    seleccionarActividadEconomica(actor, actividadEconomica);
    cargarSoporteConsultaRiesgo(actor);

    // Guardar el solicitante y validar boton editar
    guardarSolicitanteYValidarBotonEditar(actor);

  }

  private <T extends Actor> void abrirMenuSolicitante(T actor) {
    actor.attemptsTo(
        Scroll.to(Menu_Solicitante.BTN_ADICCIONAR_SOLICITANTES),
        Click.on(Menu_Solicitante.BTN_ADICCIONAR_SOLICITANTES),
        WaitUntil.the(Menu_Solicitante.ENCABEZADO_AGREGAR_SOLICITANTES, isVisible())
            .forNoMoreThan(30).seconds(),
        Click.on(Menu_Solicitante.BTN_MAXIMIZAR_MENU_ADICCIONAR_SOLICITANTE)
    );
  }


  private <T extends Actor> void seleccionarTipoDocumento(T actor, String tipoDocumento) {
    actor.attemptsTo(
        Click.on(Menu_Solicitante.SELECT_SOLICITANTE_TIPO_DOCUMENTO)
    );

    switch (tipoDocumento) {
      case "Cédula de Ciudadanía":
        actor.attemptsTo(
            Click.on(Menu_Solicitante.OPCION_SOLICITANTE_TIPO_DOCUMENTO_CC)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Tipo de documento no soportado para solicitante: " + tipoDocumento
        );
    }
  }

  private <T extends Actor> void seleccionarActividadEconomica(T actor, String actividadEconomica) {
    actor.attemptsTo(
        Click.on(Menu_Solicitante.SELECT_SOLICITANTE_ACTIVIDAD_ECONOMICA)
    );

    switch (actividadEconomica) {
      case "Empleado":
        actor.attemptsTo(
            Click.on(Menu_Solicitante.OPCION_SOLICITANTE_ACTIVIDAD_ECONOMICA_EMPLEADO)
        );
        break;

      default:
        throw new IllegalArgumentException(
            "Actividad económica no soportada para solicitante: " + actividadEconomica
        );
    }
  }

  private <T extends Actor> void ingresarDatosBasicos(
      T actor,
      String numeroDocumento,
      String primerApellido,
      String telefono,
      String correoElectronico,
      String ingresosBasicos,
      String fechaNacimiento,
      String fechaExpedicion
  ) {
    Espera.unSegundo();
    actor.attemptsTo(
        WaitUntil.the(Menu_Solicitante.TXT_SOLICITANTE_NUMERO_DOCUMENTO, isClickable())
            .forNoMoreThan(30).seconds(),
        Enter.theValue(numeroDocumento).into(Menu_Solicitante.TXT_SOLICITANTE_NUMERO_DOCUMENTO),
        Enter.theValue(primerApellido).into(Menu_Solicitante.TXT_SOLICITANTE_PRIMER_APELLIDO),
        Enter.theValue(telefono).into(Menu_Solicitante.TXT_SOLICITANTE_TELEFONO),
        Enter.theValue(correoElectronico).into(Menu_Solicitante.TXT_SOLICITANTE_CORREO_ELECTRONICO),
        Enter.theValue(ingresosBasicos).into(Menu_Solicitante.TXT_SOLICITANTE_INGRESOS_BASICOS),

        Enter.theValue(fechaNacimiento).into(Menu_Solicitante.TXT_SOLICITANTE_FECHA_NACIMIENTO),
        Enter.keyValues(Keys.TAB).into(Menu_Solicitante.TXT_SOLICITANTE_FECHA_NACIMIENTO),

        Enter.theValue(fechaExpedicion).into(Menu_Solicitante.TXT_SOLICITANTE_FECHA_EXPEDICION),
        Enter.keyValues(Keys.TAB).into(Menu_Solicitante.TXT_SOLICITANTE_FECHA_EXPEDICION)
    );
  }

  private <T extends Actor> void cargarSoporteConsultaRiesgo(T actor) {
    String rutaArchivo = Paths.get("src", "test", "resources", "data", "Dummy.pdf")
        .toAbsolutePath()
        .toString();

    actor.attemptsTo(
        Scroll.to(Menu_Solicitante.BTN_SOLICITANTE_SUBIR_SOPORTE_CONSULTA_RIESGO)
    );

    actor.attemptsTo(
        Click.on(Menu_Solicitante.BTN_SOLICITANTE_SUBIR_SOPORTE_CONSULTA_RIESGO),
        WaitUntil.the(Menu_Solicitante.BTN_SUBIR_SOPORTE_CONSULTA_RIESGO, isVisible())
            .forNoMoreThan(30).seconds(),
        Upload.theFile(Path.of(rutaArchivo)).to(Menu_Solicitante.BTN_SUBIR_SOPORTE_CONSULTA_RIESGO),
        Click.on(Menu_Solicitante.BTN_CONFIRMAR_SUBIR_SOPORTE_CONSULTA_RIESGO)
    );
  }

  private <T extends Actor> void guardarSolicitanteYValidarBotonEditar(T actor) {
    actor.attemptsTo(
        Click.on(Menu_Solicitante.BTN_GUARDAR_SOLICITANTE)
    );

    try {
      actor.attemptsTo(
          WaitUntil.the(Menu_Solicitante.BTN_EDITAR_SOLICITANTES, isVisible())
              .forNoMoreThan(30).seconds()
      );
    } catch (Exception e) {
      throw new SolicitanteNoDisponibleException(
          "Después de agregar el Solicitante no apareció el boton para editar el solicitante. "
              + "La automatización se da por terminada debido a un posible error de entorno o de aplicación.",
          e
      );
    }

    //Click en boton siguiente
    actor.attemptsTo(
        Click.on(PaginaNuevoCasoSolicitudCredito.BTN_SIGUIENTE)
    );
    //Esperar aparesca encabezado informacion general
    actor.attemptsTo(
        WaitUntil.the(PaginaNuevoCasoSolicitudCredito.ENCABEZADO_MENU_INFORMACION_GENERAL, isVisible())
            .forNoMoreThan(30).seconds()
    );

    //Guardar numero de la solicitud
    String numeroSolicitud = PaginaNuevoCasoSolicitudCredito.TXT_NUMERO_SOLICITUD.resolveFor(actor).getText();
    Serenity.setSessionVariable(VariablesDeSesion.NUMERO_SOLICITUD.getTexto()).to(numeroSolicitud);

  }

  public static AgregarSolicitante enPagina() {
    return Tasks.instrumented(AgregarSolicitante.class);
  }
}