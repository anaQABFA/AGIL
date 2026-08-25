package com.co.finandina.cet.interactions;

import com.co.finandina.cet.enums.DatosSolicitanteFF;
import com.co.finandina.utils.Espera;
import java.nio.file.Paths;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Edita / adiciona el participante en el flujo CET (FinanFast - Vehículo CET).
 *
 * <p>FLUJO MÍNIMO CORRECTO (verificado en vivo contra el caso CET, cédula 1007771954):
 * <ol>
 *   <li>Abrir modal "Adicionar Participantes" (botón "+").</li>
 *   <li>Información Búsqueda: Tipo Identificación → "Cédula de Ciudadanía",
 *       Número → del Excel, clic "Buscar Cliente" → el Core PRECARGA la mayoría de campos.</li>
 *   <li>Maximizar el modal.</li>
 *   <li>Tipo Participante → del Excel (NO siempre se autocompleta; se selecciona siempre).</li>
 *   <li>Completar SOLO los campos que el Core deja vacíos / obligatorios (los del Excel).</li>
 *   <li>Pestaña "Moneda Extranjera / PEP's / FATCA" → todos "No", Beneficiario Final → "Sí".</li>
 *   <li>Autorización Centrales y Reporte Información Financiera → "Sí".</li>
 *   <li>Adjuntar "Soporte consulta riesgos" (Dummy.pdf).</li>
 *   <li>Guardar.</li>
 * </ol>
 *
 * <p>Cada control se localiza por su atributo {@code data-render-xpath} (estable), y se manipula
 * mediante JavaScript disparando los eventos que Bizagi escucha (input/change/blur, mousedown/click).
 * Los tres tipos de control del modal son: campo de texto/fecha, autocomplete (idP_*),
 * combo dropdown (combo-{guid}) y radio booleano (Si/No).
 */
public class EditarParticipanteCet implements Task {

  @Override
  public <T extends Actor> void performAs(T actor) {
    WebDriver driver = ThucydidesWebDriverSupport.getDriver();
    JavascriptExecutor js = (JavascriptExecutor) driver;

    // Helper global reutilizado por todos los snippets: localiza el modal de
    // participante (su título puede ser "Adicionar Participantes" o "Editar Participantes").
    js.executeScript(
        "window.dlgParticipante=function(){"
            + " return [...document.querySelectorAll('.ui-dialog')].filter(function(d){"
            + "  return d.offsetParent!==null && /(Editar|Adicionar) Participantes/i.test(d.innerText);"
            + " }).pop();};");

    // ── Datos del Excel (fuente de verdad) ─────────────────────────────────────
    String numeroDoc          = DatosSolicitanteFF.NUMERO_DOCUMENTO.valor().trim();
    String tipoIdentificacion = DatosSolicitanteFF.TIPO_DOCUMENTO.valor().trim();       // "Cédula de Ciudadanía"
    String tipoParticipante   = DatosSolicitanteFF.TIPO_PARTICIPANTE.valor().trim();    // "Titular Principal"

    String segundoNombre      = DatosSolicitanteFF.SEGUNDO_NOMBRE.valor().trim();       // maria
    boolean tieneSegNombre    = esSi(DatosSolicitanteFF.TIENE_SEGUNDO_NOMBRE.valor());
    boolean tieneSegApellido  = esSi(DatosSolicitanteFF.TIENE_SEGUNDO_APELLIDO.valor());
    String ciudadExpedicion   = DatosSolicitanteFF.CIUDAD_EXPEDICION_DOCUMENTO.valor().trim();
    String ciudadResidencia   = DatosSolicitanteFF.CIUDAD_RECIDENCIA.valor().trim();
    String ciudadNacimiento   = DatosSolicitanteFF.CIUDAD_NACIMIENTO.valor().trim();
    String nacionalidad       = DatosSolicitanteFF.NACIONALIDAD.valor().trim();
    String estadoCivil        = DatosSolicitanteFF.ESTADO_CIVIL.valor().trim();         // Soltero
    String tipoVivienda       = DatosSolicitanteFF.TIPO_VIVIENDA.valor().trim();        // Propio sin Hipoteca
    String nivelEducativo     = DatosSolicitanteFF.NIVEL_EDUCATIVO.valor().trim();      // Universitario

    String actividadEconomica = DatosSolicitanteFF.ACTIVIDAD_ECONOMICA.valor().trim();  // Empleado
    String tipoProfesion      = DatosSolicitanteFF.TIPO_PROFESION.valor().trim();
    String tipoCiiu           = DatosSolicitanteFF.TIPO_CIIU.valor().trim();
    String tipoOcupacion      = DatosSolicitanteFF.TIPO_OCUPACION.valor().trim();
    String tipoContrato       = DatosSolicitanteFF.TIPO_CONTRATO.valor().trim();
    String tipoSector         = DatosSolicitanteFF.TIPO_SECTOR_ECONOMICO.valor().trim();
    String fechaInicioAct     = DatosSolicitanteFF.FECHA_INICIO_ACTIVIDAD.valor().trim();
    String empleadorActual    = DatosSolicitanteFF.EMPLEADOR_ACTUAL.valor().trim();     // Finandina
    String nitPagadora        = DatosSolicitanteFF.NIT_EMPRESA_PAGADORA.valor().trim(); // 880100605
    String ciudadTrabajo      = DatosSolicitanteFF.CIUDAD_DONDE_TRABAJA.valor().trim();

    String ingresoBasico      = DatosSolicitanteFF.INGRESOS_BASICOS.valor().trim();
    String otrosIngresos      = DatosSolicitanteFF.OTROS_INGRESOS.valor().trim();
    String ingresoVariable    = DatosSolicitanteFF.INGRESO_VARIABLE.valor().trim();
    String detalleOtros       = DatosSolicitanteFF.DETALLE_OTROS_INGRESOS.valor().trim();
    String descuentosLey      = DatosSolicitanteFF.DESCUENTOS_DE_LEY.valor().trim();
    String gastosPersonales   = DatosSolicitanteFF.GASTO_PERSONAL.valor().trim();
    String totalActivo        = DatosSolicitanteFF.TOTAL_ACTIVOS.valor().trim();
    String totalPasivo        = DatosSolicitanteFF.TOTAL_PASIVOS.valor().trim();
    boolean declaraRenta      = esSi(DatosSolicitanteFF.DECLARA_RENTA.valor());

    // ════════════════════════════════════════════════════════════════════════════
    // PASO 1 — Abrir modal Adicionar Participantes
    // ════════════════════════════════════════════════════════════════════════════
    abrirModalParticipante(js);
    Espera.tresSegundos();

    // ════════════════════════════════════════════════════════════════════════════
    // PASO 2 — Información Búsqueda + Buscar Cliente (Core precarga datos)
    // ════════════════════════════════════════════════════════════════════════════
    setCombo(js, "idP_TipoIdentificaBusqueda", tipoIdentificacion);
    Espera.unSegundo();
    setText(js, "sNumeroIdentificaciBusque", numeroDoc);
    Espera.unSegundo();
    clickBuscarCliente(js);
    Espera.esperar(4); // esperar respuesta del Core

    // ════════════════════════════════════════════════════════════════════════════
    // PASO 3 — Maximizar el modal
    // ════════════════════════════════════════════════════════════════════════════
    maximizarModal(js);
    Espera.tresSegundos(); // dar tiempo a que el Core termine de precargar los campos

    // ════════════════════════════════════════════════════════════════════════════
    // PASO 4 — Tipo Participante (se selecciona SIEMPRE; el Core no siempre lo trae)
    // ════════════════════════════════════════════════════════════════════════════
    setCombo(js, "idP_TipoParticipante", tipoParticipante);
    Espera.unSegundo();

    // ════════════════════════════════════════════════════════════════════════════
    // PASO 5 — Pestaña "Persona Natural": completar SOLO los campos vacíos del Excel
    // ════════════════════════════════════════════════════════════════════════════
    activarTab(js, "Persona Natural");
    Espera.unSegundo();

    // 5.1 Información Básica
    setAuto(js, "idM_PersonaNatural.idP_CiudadExpedicion", ciudadExpedicion);
    setText(js, "idM_PersonaNatural.sSegundoNombre", segundoNombre);
    setRadioBool(js, "idM_PersonaNatural.bTieneSegundoNombre", tieneSegNombre);
    setRadioBool(js, "idM_PersonaNatural.bTieneSegundoApellido", tieneSegApellido);
    setAuto(js, "idM_PersonaNatural.M_InformacionResidencia.idPCiudadResidencia", ciudadResidencia);
    setAuto(js, "idM_PersonaNatural.idP_Nacionalidad", nacionalidad);
    setAuto(js, "idM_PersonaNatural.idP_Ciudadnacimiento", ciudadNacimiento);
    setRadioByText(js, "idM_PersonaNatural.idP_Estadocivil", estadoCivil);
    setRadioByText(js, "idM_PersonaNatural.idP_Niveleducativo", nivelEducativo);
    setCombo(js, "idM_PersonaNatural.M_InformacionResidencia.idP_TipoVivienda", tipoVivienda);

    // 5.2 Actividad Económica
    setCombo(js, "idM_PersonaNatural.M_Actividadeconomica.idP_TipoActividadEconomica", actividadEconomica);
    Espera.unSegundo();
    setCombo(js, "idM_PersonaNatural.M_Actividadeconomica.idP_TipoProfesion", tipoProfesion);
    setCombo(js, "idM_PersonaNatural.M_Actividadeconomica.idP_TipoCIIU", tipoCiiu);
    setCombo(js, "idM_PersonaNatural.M_Actividadeconomica.idP_TipoOcupacion", tipoOcupacion);
    setCombo(js, "idM_PersonaNatural.M_Actividadeconomica.idP_TipoContrato", tipoContrato);
    setCombo(js, "idM_PersonaNatural.M_Actividadeconomica.idP_TipoSectorEconomico", tipoSector);
    setText(js, "idM_PersonaNatural.M_Actividadeconomica.dFechaInicioActividad", fechaInicioAct);
    setText(js, "idM_PersonaNatural.M_Actividadeconomica.sEmpleadorActual", empleadorActual);
    setText(js, "idM_PersonaNatural.M_Actividadeconomica.sNITempresaPagadora", nitPagadora);
    setAuto(js, "idM_PersonaNatural.M_Actividadeconomica.idP_Ciudadtrabajo", ciudadTrabajo);

    // 5.3 Ingresos / Egresos
    setText(js, "idM_PersonaNatural.M_Datosfinancieros_PN.cIngresoBasico", ingresoBasico);
    setText(js, "idM_PersonaNatural.M_Datosfinancieros_PN.cOtrosIngresos", otrosIngresos);
    setText(js, "idM_PersonaNatural.M_Datosfinancieros_PN.cIngresoVariable", ingresoVariable);
    setText(js, "idM_PersonaNatural.M_Datosfinancieros_PN.sDetalleOtrosIngresos", detalleOtros);
    setText(js, "idM_PersonaNatural.M_Datosfinancieros_PN.cDescuentosdeLey", descuentosLey);
    setText(js, "idM_PersonaNatural.M_Datosfinancieros_PN.cGastosPersonales", gastosPersonales);
    setText(js, "idM_PersonaNatural.M_Datosfinancieros_PN.cTotalActivo", totalActivo);
    setText(js, "idM_PersonaNatural.M_Datosfinancieros_PN.cTotalPasivo", totalPasivo);
    setRadioBool(js, "idM_PersonaNatural.M_Datosfinancieros_PN.bDeclaraRenta", declaraRenta);

    // 5.4 Autorización Centrales → Sí
    setRadioBool(js, "idM_PersonaNatural.bAutorizacentralesderiesgo", true);

    // 5.5 Soporte consulta riesgos (Dummy.pdf)
    adjuntarSoporteRiesgos(actor, js);
    Espera.dosSegundos();

    // ════════════════════════════════════════════════════════════════════════════
    // PASO 6 — Pestaña "Moneda Extranjera / PEP's / FATCA"
    //          Todo "No"; Beneficiario Final → "Sí"
    // ════════════════════════════════════════════════════════════════════════════
    activarTab(js, "Moneda Extranjera");
    Espera.unSegundo();

    setRadioBool(js, "M_OperacionMonedaExtranjFF.bEfectuaOperacionesInterna", false);
    setRadioBool(js, "M_OperacionMonedaExtranjFF.bPatrimonioenelExtranjero", false);
    setRadioBool(js, "M_OperacionMonedaExtranjFF.bProductosFinanEnExterior", false);
    setRadioBool(js, "idM_DeclaracionFACTA.bEsCiudadanResidfiscalEEUU", false);
    setRadioBool(js, "idM_DeclaracionFACTA.bResidenteFiscalOtroPais", false);
    setRadioBool(js, "EsClientePEP", false);
    setRadioBool(js, "bParticBenefiFinalProducto", true);
    Espera.unSegundo();

    // ════════════════════════════════════════════════════════════════════════════
    // PASO 7 — Guardar
    // ════════════════════════════════════════════════════════════════════════════
    activarTab(js, "Persona Natural"); // volver para que el botón Guardar quede accesible
    Espera.unSegundo();
    clickGuardar(js);
    Espera.tresSegundos();

    // Eliminar overlay residual que podría bloquear el siguiente clic
    js.executeScript(
        "document.querySelectorAll('.ui-widget-overlay').forEach(function(o){"
            + " if(o.parentNode) o.parentNode.removeChild(o); });");
    Espera.unSegundo();
  }

  // ═══════════════════════════════════════════════════════════════════════════════
  // HELPERS DE NEGOCIO
  // ═══════════════════════════════════════════════════════════════════════════════

  private void abrirModalParticipante(JavascriptExecutor js) {
    js.executeScript(
        "var b=[...document.querySelectorAll('li')].find(function(e){"
            + " return e.offsetParent!==null && e.getAttribute('title')==='Adicionar Participantes'"
            + " && e.getAttribute('data-action')==='add';});"
            + "if(!b){b=[...document.querySelectorAll(\"li[title='Adicionar Participantes']\")]"
            + ".find(function(e){return e.offsetParent!==null;});}"
            + "if(b){b.scrollIntoView({block:'center'});"
            + "['mousedown','mouseup','click'].forEach(function(t){"
            + " b.dispatchEvent(new MouseEvent(t,{bubbles:true}));});}");
  }

  private void clickBuscarCliente(JavascriptExecutor js) {
    js.executeScript(
        "var d=dlgParticipante();"
            + "var b=[...d.querySelectorAll('input,button')].find(function(x){"
            + " return /Buscar Cliente/i.test(x.value||x.innerText||'');});"
            + "if(b){['mousedown','mouseup','click'].forEach(function(t){"
            + " b.dispatchEvent(new MouseEvent(t,{bubbles:true}));});}");
  }

  private void maximizarModal(JavascriptExecutor js) {
    js.executeScript(
        "var d=dlgParticipante();"
            + "var m=d.querySelector('.ui-dialog-titlebar-maximize');"
            + "if(m){['mousedown','mouseup','click'].forEach(function(t){"
            + " m.dispatchEvent(new MouseEvent(t,{bubbles:true}));});}");
  }

  private void activarTab(JavascriptExecutor js, String textoTab) {
    js.executeScript(
        "var d=dlgParticipante();"
            + "var txt=arguments[0];"
            + "var a=[...d.querySelectorAll('a.ui-tabs-anchor')].find(function(x){"
            + " return new RegExp(txt,'i').test(x.innerText);});"
            + "if(a){a.scrollIntoView({block:'center'});"
            + "['mousedown','mouseup','click'].forEach(function(t){"
            + " a.dispatchEvent(new MouseEvent(t,{bubbles:true}));});}",
        textoTab);
  }

  /** Adjunta el Dummy.pdf en el control "Soporte consulta riesgos". */
  private <T extends Actor> void adjuntarSoporteRiesgos(T actor, JavascriptExecutor js) {
    String ruta = resolverRutaArchivo("Dummy.pdf");
    try {
      // ── 1. Abrir el sub-modal "Subir un archivo" haciendo clic en el link/botón
      //       del control de soporte (icono clip / "Adjuntar"). ──────────────────
      js.executeScript(
          "var d=dlgParticipante();"
              + "var g=d.querySelector(\"[data-render-xpath='idM_PersonaNatural.fSoporteconsultariegos']\");"
              + "if(!g) return 'NF';"
              + "var a=g.querySelector('a, button, .ui-bizagi-render-file-add, [class*=add], [class*=upload]');"
              + "if(a){a.scrollIntoView({block:'center'});"
              + "['mousedown','mouseup','click'].forEach(function(e){"
              + " a.dispatchEvent(new MouseEvent(e,{bubbles:true}));});}"
              + "return a?'OPEN':'NOLINK';");
      Espera.dosSegundos(); // dar tiempo a que abra el diálogo "Subir un archivo"

      // ── 2. Localizar el input[type=file] del sub-modal y enviar la ruta. ───────
      // El componente de Bizagi crea un input file nativo ("Seleccionar archivo").
      Object inputFile = js.executeScript(
          "var f=[...document.querySelectorAll(\"input[type='file']\")]"
              + ".filter(function(x){return x.offsetParent!==null;}).pop()"
              + " || [...document.querySelectorAll(\"input[type='file']\")].pop();"
              + "if(f){f.style.display='block';f.style.visibility='visible';"
              + "f.style.opacity=1;f.removeAttribute('hidden');}"
              + "return f;");
      if (!(inputFile instanceof WebElement)) {
        System.out.println("[WARN] adjuntarSoporteRiesgos: no se encontró input[type=file].");
        return;
      }
      ((WebElement) inputFile).sendKeys(ruta);
      js.executeScript("arguments[0].dispatchEvent(new Event('change',{bubbles:true}));", inputFile);
      Espera.dosSegundos(); // el sub-modal ahora muestra "Dummy.pdf" seleccionado

      // ── 3. Clic en el botón "Subir" del sub-modal "Subir un archivo". ─────────
      // Es CRÍTICO: sin este clic el archivo nunca se carga y el Guardar falla.
      Object subio = js.executeScript(
          "var btns=[...document.querySelectorAll('button,input[type=button],input[type=submit],a')]"
              + ".filter(function(b){return b.offsetParent!==null;});"
              + "var b=btns.find(function(x){"
              + " return /^\\s*Subir\\s*$/i.test(x.innerText||x.value||'');});"
              + "if(!b) return 'NOSUBIR';"
              + "b.scrollIntoView({block:'center'});"
              + "['mousedown','mouseup'].forEach(function(e){"
              + " b.dispatchEvent(new MouseEvent(e,{bubbles:true}));});"
              + "b.click();" // click nativo: dispara el handler real de Bizagi
              + "return 'SUBIR_OK';");
      if ("NOSUBIR".equals(subio)) {
        System.out.println("[WARN] adjuntarSoporteRiesgos: no se encontró el botón 'Subir'.");
      }
      // ── 4. Esperar a que el sub-modal cierre y Bizagi procese la carga. ───────
      Espera.esperar(4);
    } catch (Exception e) {
      System.out.println("[WARN] adjuntarSoporteRiesgos: " + e.getMessage());
    }
  }

  private void clickGuardar(JavascriptExecutor js) {
    js.executeScript(
        "var d=dlgParticipante();"
            + "if(!d) return 'NODLG';"
            + "var b=[...d.querySelectorAll('button,input[type=button],input[type=submit]')]"
            + ".find(function(x){return /^\\s*Guardar\\s*$/i.test((x.innerText||x.value||'').trim());});"
            + "if(!b) return 'NOBTN';"
            + "b.scrollIntoView({block:'center'});"
            + "['mousedown','mouseup'].forEach(function(t){"
            + " b.dispatchEvent(new MouseEvent(t,{bubbles:true}));});"
            + "b.click();" // click nativo: dispara el handler real de Bizagi
            + "return 'OK';");
  }

  // ═══════════════════════════════════════════════════════════════════════════════
  // HELPERS DE CONTROL (localizan por data-render-xpath y disparan eventos Bizagi)
  // ═══════════════════════════════════════════════════════════════════════════════

  /** Campo de texto / fecha. */
  private void setText(JavascriptExecutor js, String renderXpath, String valor) {
    if (valor == null) return;
    js.executeScript(
        "var d=dlgParticipante();"
            + "var g=d.querySelector(\"[data-render-xpath='\"+arguments[0]+\"']\");"
            + "if(!g) return 'NF';"
            + "var i=g.querySelector(\"input[type='text'],input:not([type]),textarea\");"
            + "if(!i) return 'NOINP';"
            + "i.scrollIntoView({block:'center'});i.focus();i.value='';i.value=arguments[1];"
            + "i.dispatchEvent(new Event('input',{bubbles:true}));"
            + "i.dispatchEvent(new Event('change',{bubbles:true}));"
            + "i.dispatchEvent(new Event('blur',{bubbles:true}));return 'OK';",
        renderXpath, valor);
  }

  /** Autocomplete (idP_*): escribe y selecciona la opción coincidente. */
  private void setAuto(JavascriptExecutor js, String renderXpath, String valor) {
    if (valor == null || valor.isEmpty()) return;

    // Cerrar cualquier lista de autocomplete previa que pudiera quedar abierta
    // (evita que un campo capture la lista del campo anterior).
    js.executeScript(
        "[...document.querySelectorAll('ul.ui-autocomplete')].forEach(function(u){u.style.display='none';});"
            + "if(document.activeElement && document.activeElement.blur) document.activeElement.blur();");
    Espera.unSegundo();

    // Intentar hasta 3 veces (Bizagi a veces tarda en responder la lista del Core).
    for (int intento = 1; intento <= 3; intento++) {
      js.executeScript(
          "var d=dlgParticipante();"
              + "var g=d.querySelector(\"[data-render-xpath='\"+arguments[0]+\"']\");"
              + "if(!g) return 'NF';"
              + "var i=g.querySelector('input.ui-autocomplete-input')||g.querySelector('input');"
              + "if(!i) return 'NOINP';"
              + "i.scrollIntoView({block:'center'});i.focus();"
              + "i.value='';i.dispatchEvent(new Event('input',{bubbles:true}));"
              + "i.value=arguments[1];"
              + "i.dispatchEvent(new Event('input',{bubbles:true}));"
              + "i.dispatchEvent(new KeyboardEvent('keydown',{bubbles:true,key:'a'}));"
              + "i.dispatchEvent(new KeyboardEvent('keyup',{bubbles:true,key:'a'}));return 'TYPED';",
          renderXpath, valor);
      Espera.dosSegundos(); // esperar la lista del autocomplete

      Object res = js.executeScript(
          "var val=arguments[0];"
              + "var lst=[...document.querySelectorAll('ul.ui-autocomplete')].filter(function(u){"
              + " return u.offsetParent!==null && u.querySelectorAll('li').length>0;}).pop();"
              + "if(!lst) return 'NOLIST';"
              + "var lis=[...lst.querySelectorAll('li')];"
              + "var li=lis.find(function(x){return x.innerText.trim().toLowerCase()===val.toLowerCase();})"
              + " || lis.find(function(x){return x.innerText.trim().toLowerCase().indexOf(val.toLowerCase())>=0;})"
              + " || lis[0];"
              + "if(!li) return 'NOOPT';"
              + "var t=li.querySelector('a')||li;"
              + "['mouseover','mousedown','mouseup','click'].forEach(function(e){"
              + " t.dispatchEvent(new MouseEvent(e,{bubbles:true}));});return 'OK';",
          valor);
      Espera.unSegundo();

      // Verificar que el valor quedó realmente seteado en el input.
      Object val = js.executeScript(
          "var d=dlgParticipante();"
              + "var g=d.querySelector(\"[data-render-xpath='\"+arguments[0]+\"']\");"
              + "var i=g?g.querySelector('input'):null;return i?i.value:'';",
          renderXpath);
      if (val != null && !val.toString().trim().isEmpty()) {
        return; // éxito
      }
      System.out.println("[INFO] setAuto reintento " + intento + " para " + renderXpath + " (res=" + res + ")");
    }
    System.out.println("[WARN] setAuto: no se pudo completar " + renderXpath + " con '" + valor + "'");
  }

  /** Combo dropdown (combo-{guid}): abre el listbox y elige la opción por texto. */
  private void setCombo(JavascriptExecutor js, String renderXpath, String valor) {
    if (valor == null || valor.isEmpty()) return;

    for (int intento = 1; intento <= 3; intento++) {
      // Abrir el combo
      Object abrio = js.executeScript(
          "var d=dlgParticipante();"
              + "var g=d.querySelector(\"[data-render-xpath='\"+arguments[0]+\"']\");"
              + "if(!g) return 'NF';"
              + "var c=g.querySelector(\"input[id^='combo-']\");"
              + "if(!c) return 'NOCOMBO';"
              + "c.scrollIntoView({block:'center'});"
              + "c.dispatchEvent(new MouseEvent('mousedown',{bubbles:true}));"
              + "c.dispatchEvent(new MouseEvent('click',{bubbles:true}));c.focus();"
              + "window.__cetCombo=c.id;return 'OPEN';",
          renderXpath);
      if ("NF".equals(abrio) || "NOCOMBO".equals(abrio)) {
        Espera.unSegundo();
        continue; // el campo aún no está renderizado; reintentar
      }
      Espera.unSegundo();

      // Seleccionar la opción por texto
      js.executeScript(
          "var val=arguments[0];"
              + "var lb=document.getElementById('listbox-'+window.__cetCombo.replace('combo-',''));"
              + "if(!lb) return 'NOLB';"
              + "var lis=[...lb.querySelectorAll('li')];"
              + "var o=lis.find(function(x){return x.innerText.trim().toLowerCase()===val.toLowerCase();})"
              + " || lis.find(function(x){return x.innerText.trim().toLowerCase().indexOf(val.toLowerCase())>=0;});"
              + "if(!o) return 'NOOPT';"
              + "['mousedown','mouseup','click'].forEach(function(e){"
              + " o.dispatchEvent(new MouseEvent(e,{bubbles:true}));});return 'OK';",
          valor);
      Espera.unSegundo();

      // Verificar que el combo tomó el valor
      Object val = js.executeScript(
          "var d=dlgParticipante();"
              + "var g=d.querySelector(\"[data-render-xpath='\"+arguments[0]+\"']\");"
              + "var c=g?g.querySelector(\"input[id^='combo-']\"):null;return c?c.value:'';",
          renderXpath);
      if (val != null && !val.toString().trim().isEmpty()
          && !val.toString().toLowerCase().contains("por favor")
          && !val.toString().trim().equals("-")) {
        return; // éxito
      }
      System.out.println("[INFO] setCombo reintento " + intento + " para " + renderXpath);
    }
    System.out.println("[WARN] setCombo: no se pudo completar " + renderXpath + " con '" + valor + "'");
  }

  /** Radio booleano (Si/No). */
  private void setRadioBool(JavascriptExecutor js, String renderXpath, boolean si) {
    js.executeScript(
        "var d=dlgParticipante();"
            + "var g=d.querySelector(\"[data-render-xpath='\"+arguments[0]+\"']\");"
            + "if(!g) return 'NF';"
            + "var sel=arguments[1]?\"input[id$='yes']\":\"input[id$='no']\";"
            + "var r=g.querySelector(sel);"
            + "if(!r) return 'NORADIO';"
            + "var lbl=g.querySelector(\"label[for='\"+r.id+\"']\")||r;"
            + "lbl.scrollIntoView({block:'center'});"
            + "['mousedown','mouseup','click'].forEach(function(e){"
            + " lbl.dispatchEvent(new MouseEvent(e,{bubbles:true}));});return 'OK';",
        renderXpath, si);
  }

  /** Radio multi-opción seleccionado por el texto de su label (Nivel educativo, Estado civil). */
  private void setRadioByText(JavascriptExecutor js, String renderXpath, String texto) {
    if (texto == null || texto.isEmpty()) return;
    js.executeScript(
        "var d=dlgParticipante();"
            + "var g=d.querySelector(\"[data-render-xpath='\"+arguments[0]+\"']\");"
            + "if(!g) return 'NF';"
            + "var txt=arguments[1].toLowerCase();"
            + "var labels=[...g.querySelectorAll('label')];"
            + "var lbl=labels.find(function(l){return l.innerText.trim().toLowerCase()===txt;})"
            + " || labels.find(function(l){return l.innerText.trim().toLowerCase().indexOf(txt)>=0;});"
            + "if(!lbl) return 'NOOPT';"
            + "lbl.scrollIntoView({block:'center'});"
            + "['mousedown','mouseup','click'].forEach(function(e){"
            + " lbl.dispatchEvent(new MouseEvent(e,{bubbles:true}));});return 'OK';",
        renderXpath, texto);
  }

  // ═══════════════════════════════════════════════════════════════════════════════
  // UTILIDADES
  // ═══════════════════════════════════════════════════════════════════════════════

  private static boolean esSi(String v) {
    if (v == null) return false;
    String s = v.trim().toLowerCase();
    return s.equals("si") || s.equals("sí") || s.equals("true") || s.equals("1");
  }

  /** Resuelve la ruta del archivo de soporte (classpath o ruta relativa). */
  static String resolverRutaArchivo(String nombreArchivo) {
    java.net.URL url = EditarParticipanteCet.class.getClassLoader().getResource("data/" + nombreArchivo);
    if (url != null) {
      try { return Paths.get(url.toURI()).toAbsolutePath().toString(); }
      catch (Exception ignored) { /* fallback abajo */ }
    }
    return Paths.get("src", "test", "resources", "data", nombreArchivo).toAbsolutePath().toString();
  }

  public static EditarParticipanteCet enPagina() {
    return Tasks.instrumented(EditarParticipanteCet.class);
  }
}
