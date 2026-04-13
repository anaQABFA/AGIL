package com.co.finandina.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class MenuEditarSolicitante {

  public static final Target ENCABEZADO_EDITAR_SOLICITANTES = Target.the(
          "Encabezado que indica que se abrio el menu para editar solicitante")
      .locatedBy("//span[contains(text(), 'Editar Solicitantes')]");
  public static final Target BTN_MAXIMIZAR_MENU_EDITAR_SOLICITANTE = Target.the(
          "Boton para maximizar el menu para editar Solicitante")
      .locatedBy("//*[contains(@class, 'titlebar-maximize')]");
  public static final Target ENCABEZADO_CATEGORIA_INFORMACION_BASICA_EDITAR_SOLICITANTE = Target.the(
          "Encabezado categoria informacion basica")
      .locatedBy("//a[@title = 'Información Básica']");
  public static final Target RADIOBUTTON_NO_SEGUNDO_NOMBRE = Target.the(
          "Radiobuton No para seleccionar si tiene segundo nombre")
      .locatedBy("//div[@data-render-xpath = 'PersonaNatural.bTieneSegundoNombre']//label[normalize-space()='No']");
  public static final Target RADIOBUTTON_NO_SEGUNDO_APELLIDO = Target.the(
          "Radiobuton No para seleccionar si tiene segundo apellido")
      .locatedBy("//div[@data-render-xpath = 'PersonaNatural.bTieneSegundoApellido']//label[normalize-space()='No']");
  public static final Target SELECTOR_ESTADO_CIVIL = Target.the(
          "Selector estado civil")
      .locatedBy("//input[@id = 'combo-347489c9-c622-484f-ad10-4567d714f8ef']");
  public static final Target OPCION_SOLTERO_ESTADO_CIVIL = Target.the(
          "Opcion soltero estado civil")
      .locatedBy("//li[@id = 'opt-1']");
  public static final Target SELECTOR_DEPARTAMENTO_NACIMIENTO = Target.the(
          "Selector departamento de nacimiento")
      .locatedBy("//input[@id = 'combo-dc72828b-2353-4fd8-b794-bb3547d4c0e6']");
  public static final Target OPCION_CUNDINAMARCA_DEPARTAMENTO = Target.the(
          "Opcion cundinamarca departamento nacimiento")
      .locatedBy("//li[@id = 'opt-14']");
  public static final Target SELECTOR_CIUDAD_NACIMIENTO = Target.the(
          "Selector ciudad de nacimiento")
      .locatedBy("//input[@id = 'combo-073e3164-6614-43d9-a739-beb12355e8af']");
  public static final Target OPCION_CHIA_CIUDAD = Target.the(
          "Opcion chia como ciudad")
      .locatedBy("//li[@id = 'opt-101']");
  public static final Target SELECTOR_CIUDAD_EXPEDICION_DOCUMENTO = Target.the(
          "Selector ciudad de expedicion del documento")
      .locatedBy("//input[@id = 'combo-2d606984-4c14-4abc-884d-f556cd371943']");
  public static final Target SELECTOR_DEPARTAMENTO_RESIDENCIA = Target.the(
          "Selector departamento de residencia")
      .locatedBy("//input[@id = 'combo-197695d5-e287-49be-a125-1b7ba58272be']");
  public static final Target SELECTOR_CIUDAD_RESIDENCIA = Target.the(
          "Selector ciudad de residencia")
      .locatedBy("//input[@id = 'combo-d0770e0c-22f5-454c-a44d-d920e24ba4e3']");
  public static final Target TXT_FECHA_ANTIGUEDAD_DOMICILIO = Target.the(
          "Campo de texto donde se introduce la fecha de antiguedad del domicilio")
      .locatedBy("//input[@aria-labelledby = 'label-b9f39823-f9b5-4bd0-9c90-503d6176bd9d']");
  public static final Target SELECTOR_TIPO_VIVIENDA = Target.the(
          "Selector tipo de vivienda")
      .locatedBy("//input[@id= 'combo-cd1d6e53-07ab-4518-a87e-75d5898b2e2b']");
  public static final Target OPCION_PROPIO_SIN_HIPOTECA_TIPO_VIVIENDA = Target.the(
          "Opcion propio sin hipoteca tipo de vivienda")
      .locatedBy("//li[@id= 'opt-1']");
  public static final Target BTN_CREAR_DIRECCIONES = Target.the(
          "Boton de crear direcciones")
      .locatedBy("//input[contains(@value, 'Crear Direcciones')]");
  public static final Target ENCABEZADO_CREAR_DIRECCIONES = Target.the(
          "Encabezado Menus Crear Direcciones")
      .locatedBy("//span[contains(text(), 'Crear Direcciones')]");
  public static final Target BTN_DIRECCION_RURAL = Target.the(
          "Boton para crear la direccion rural")
      .locatedBy("//input[@title = 'Rural']");
  public static final Target SELECTOR_VEREDA = Target.the(
          "Selector vereda")
      .locatedBy("//input[@id= 'combo-d3023382-cef2-4da3-86ff-fa56da5e5721']");
  public static final Target OPCION_CERCA_DE_PIEDRA_VEREDA = Target.the(
          "Opcion CERCA DE PIEDRA para el selector vereda")
      .locatedBy("//LI[@id= 'opt-4823']");
  public static final Target BTN_CREAR_DIRECCION_RESIDENCIAL = Target.the(
          "Boton crear direccion residencial")
      .locatedBy("//input[@title = 'Crear Dirección Residencia']");
  public static final Target BTN_CREAR_DIRECCION_OFICINA = Target.the(
          "Boton crear direccion oficina")
      .locatedBy("//input[@title = 'Crear Dirección Oficina']");
  public static final Target BTN_GUARDAR_DIRECCIONES = Target.the(
          "Boton guardar direcciones")
      .locatedBy("//div[@class='ui-dialog ui-widget ui-widget-content ui-corner-all ui-front ui-dialog-buttons ui-draggable']//span[contains(text(), 'Guardar')]");
  public static final Target ENCABEZADO_CATEGORIA_ACTIVIDAD_ECONOMICA_EDITAR_SOLICITANTE = Target.the(
          "Encabezado categoria actividad economica")
      .locatedBy("//a[@title = 'Actividad Económica']");
  public static final Target SELECTOR_TIPO_CONTRATO = Target.the(
          "Selector de tipo contrato ")
      .locatedBy("//input[@id= 'combo-0fe7cec9-684b-497d-bbcc-bcadf3ada2c8']");
  public static final Target OPCION_INDEFINIDO_TIPO_CONTRATO = Target.the(
          "Opcion Indefinido de tipo contrato ")
      .locatedBy("//li[@id= 'opt-2']");
  public static final Target TXT_FECHA_INICIO_ACTIVIDAD = Target.the(
          "Caja de texto donde se ingresa la fecha de inicio de la actividad")
      .locatedBy("//input[@aria-labelledby= 'label-821c1310-a0bd-462e-a9b5-bd648864148c']");
  public static final Target TXT_FECHA_INGRESO_TRABAJO_ACTUAL = Target.the(
          "Caja de texto donde se ingresa la fecha de ingreso al trabajo actual")
      .locatedBy("//input[@aria-labelledby= 'label-8b2dcbf3-6bdc-4263-ba7b-9ebae96fa6e8']");
  public static final Target TXT_FECHA_INGRESO_TRABAJO_ANTERIOR = Target.the(
          "Caja de texto donde se ingresa la fecha de ingreso al trabajo anterior")
      .locatedBy("label-6251266f-e9a3-4d4a-bef2-3f2f74f01505']");
  public static final Target TXT_FECHA_FINALIZACION_TRABAJO_ANTERIOR = Target.the(
          "Caja de texto donde se ingresa la fecha de finalizacion al trabajo anterior")
      .locatedBy("//input[@aria-labelledby= 'label-ec92f486-dec0-40de-acf6-6caeb94726c8");
  public static final Target TXT_EMPLEADOR_ANTERIOR = Target.the(
          "Caja de texto donde se ingresa la el empleador anterior")
      .locatedBy("//input[@aria-labelledby= 'label-28a68c72-bc8b-467c-a91f-84780d4b801d']");
  public static final Target TXT_TIPO_PROFESION = Target.the(
          "Caja de texto donde se ingresa el tipo de profesion")
      .locatedBy("//div[@data-render-xpath = 'ActividadEconomica.TipoProfesion']//input[@type = 'text']");
  public static final Target TXT_TIPO_OCUPACION = Target.the(
          "Caja de texto donde se ingresa el tipo de ocupacion")
      .locatedBy("//div[@data-render-xpath = 'ActividadEconomica.TipoOcupacion']//input[@type = 'text']");
  public static final Target TXT_TIPO_CIIU = Target.the(
          "Caja de texto donde se ingresa el  tipo CIIU")
      .locatedBy("//div[@data-render-xpath = 'ActividadEconomica.TipoCIIU']//input[@type = 'text']");
  public static final Target SELECTOR_TIPO_SECTOR_ECONOMICO = Target.the(
          "Selector sector economico")
      .locatedBy("//input[@id= 'combo-07d54932-4be8-4240-b70b-8af797975937']");
  public static final Target OPCION_FINANCIERO_TIPO_SECTOR_ECONOMICO = Target.the(
          "Opcion de Financiero para tipo CIIU")
      .locatedBy("//li[@id= 'opt-7']");
  public static final Target ENCABEZADO_CATEGORIA_INFORMACION_FINANCIERA_EDITAR_SOLICITANTE = Target.the(
          "Encabezado categoria informacion financiera")
      .locatedBy("//a[@title = 'Información Financiera']");
  public static final Target TXT_TOTAL_ACTIVOS = Target.the(
          "Caja de texto donde se ingresa el total de activos")
      .locatedBy("//input[@aria-labelledby= 'label-f3e4b83f-6663-41d0-9518-da6a164da0f8']");
  public static final Target TXT_GASTO_PERSONAL = Target.the(
          "Caja de texto donde se ingresa el gasto personal")
      .locatedBy("//input[@aria-labelledby= 'label-6683058d-6d55-4792-8669-e9f5c78e005b']");
  public static final Target TXT_TOTAL_PASIVOS = Target.the(
          "Caja de texto donde se ingresa el total de pasivos")
      .locatedBy("//input[@aria-labelledby= 'label-906569a8-f674-407c-a330-cf482aaca170']");
  public static final Target ENCABEZADO_CATEGORIA_INFORMACION_ADICIONAL_EDITAR_SOLICITANTE = Target.the(
          "Encabezado categoria informacion adicional")
      .locatedBy("//a[@title = 'Información Adicional']");

  public static final Target RADIOBUTTON_NO_PREGUNTA_B = Target.the(
          "Radiobuton No para responder la pregunta de informacion adicional B")
      .locatedBy("//div[@data-render-xpath = 'idDeclaraciondeFACTSFA.bFamRepreDerInterna']//label[normalize-space()='No']");
  public static final Target RADIOBUTTON_NO_PREGUNTA_C = Target.the(
          "Radiobuton No para responder la pregunta de informacion adicional C")
      .locatedBy("//div[@data-render-xpath = 'idDeclaraciondeFACTSFA.bFuncionarioPublico']//label[normalize-space()='No']");
  public static final Target RADIOBUTTON_NO_PREGUNTA_RESIDENTE_EE = Target.the(
          "Radiobuton No para responder la pregunta de informacion adicional residente en EE.UU")
      .locatedBy("//div[@data-render-xpath = 'idDeclaraciondeFACTSFA.bCiudadResidenEE']//label[normalize-space()='No']");
  public static final Target RADIOBUTTON_NO_PREGUNTA_RESIDENTE_PAIS_DIFERENTE = Target.the(
          "Radiobuton No para responder la pregunta de informacion adicional residente en pais diferente")
      .locatedBy("//div[@data-render-xpath = 'idDeclaraciondeFACTSFA.bResFiscalPaisDiferen']//label[normalize-space()='No']");
  public static final Target BTN_GUARDAR = Target.the(
          "Boton guardar")
      .locatedBy("//span[contains(text(), 'Guardar')]");
  public static final Target RADIOBUTTON_NO_DECLARAR_PREEXISTENCIA = Target.the(
          "Radiobutton no para declarar preexistencia")
      .locatedBy("//div[@data-render-xpath = 'PersonaNatural.DeclaraPreexistencia']//label[normalize-space()='No']");
  public static final Target RADIOBUTTON_NO_EMPLEADO_BANCO = Target.the(
          "Radiobutton no para empleado banco")
      .locatedBy("//div[@data-render-xpath = 'VariablesControl.EsEmpleadoBanco']//label[normalize-space()='No']");
  public static final Target ENCABEZADO_CATEGORIA_INFORMACION_DE_CONTACTO_EDITAR_SOLICITANTE = Target.the(
          "Encabezado categoria informacion de contacto")
      .locatedBy("//a[@title = 'Información de contacto']");
  public static final Target SELECTOR_ZONA_RECIDENCIAL = Target.the(
          "Selector zona recidencial")
      .locatedBy("//input[@id= 'combo-133b48c5-686d-43d3-9fa5-50e808fbbcb1']");
  public static final Target OPCION_RURAL_ZONA_RECIDENCIAL = Target.the(
          "Opcion Rural del selector zona recidencial")
      .locatedBy("//li[@id= 'opt-1']");
  public static final Target TXT_TELEFONO_RECIDENCIA = Target.the(
          "Caja de texto donde se ingresa el telefono de recidencia")
      .locatedBy("//input[@aria-labelledby= 'label-f415baa8-8571-4a28-bdb1-4901ed3daab1']");
  public static final Target TXT_BARRIO = Target.the(
          "Caja de texto donde se ingresa el barrio")
      .locatedBy("//input[@aria-labelledby= 'label-66766385-dcb2-46e8-8d6b-9123ff7a784c']");
  public static final Target SELECTOR_ESTRACTO_VIVIENDA = Target.the(
          "Selector estracto de vivienda")
      .locatedBy("//input[@id = 'combo-15bec34e-9bd5-4b2a-af02-71e81b50c7af']");
  public static final Target OPCION_2_ESTRACTO_VIVIENDA = Target.the(
          "Opcion 2 del selector estracto de vivienda")
      .locatedBy("//li[@id = 'opt-52']");
  public static final Target SELECTOR_CIUDAD_DONDE_TRABAJA = Target.the(
          "selector ciudad donde trabaja")
      .locatedBy("//input[@id = 'combo-5024f8fa-af93-4a79-bc0f-242a88a3ddeb']");
  public static final Target OPCION_CHIA_CIUDAD_DONDE_TRABAJA = Target.the(
          "Opcion CHIA del selector ciudad donde trabaja")
      .locatedBy("//li[@id = 'opt-101']");
  public static final Target TXT_TELEFONO_OFICINA = Target.the(
          "Campo de texto donde se ingresa el telefono de la oficina")
      .locatedBy("//input[@aria-labelledby= 'label-5b027f55-11e3-4d6a-bdbe-7738e3f80066']");
  public static final Target SELECTOR_TIPO_CONTRIBUYENTE = Target.the(
          "Selector tipo contribuyente")
      .locatedBy("//input[@id = 'combo-af666da0-f9c4-42b7-be6c-7e4fa07cff43']");
  public static final Target OPCION_REGIMEN_COMUN_TIPO_CONTRIBUYENTE = Target.the(
          "Opcion Regimen Comun del selector tipo contribuyente")
      .locatedBy("//li[@id = 'opt-2']");
  public static final Target ENCABEZADO_CATEGORIA_ESTADO_DE_SALUD_EDITAR_SOLICITANTE = Target.the(
          "Encabezado categoria estado de salud")
      .locatedBy("//a[@title = 'Estado de Salud']");
  public static final Target RADIOBUTTON_NO_PREGUNTAS_LISTA_CHEQUEO = Target.the(
          "Radiobutton opcion no como respuesta a la lista de chequeo")
      .locatedBy("//div[@data-render-id = '475d6a97-f063-4210-86cd-fed0e4b95518']//label[normalize-space()='No']");
  public static final Target RADIOBUTTON_NO_DECLARACION_ENFERMEDAD_DIFERENTE = Target.the(
          "Radiobutton opcion no como respuesta a la declaracion de una enfermedad diferente")
      .locatedBy("//div[@data-render-xpath = 'DeclaracionAsegurabilidad.PadeceEnfermedadDiferente']//label[normalize-space()='No']");
  public static final Target TXT_PESO = Target.the(
          "Campo de texto donde se ingresa el peso")
      .locatedBy("//input[@aria-labelledby = 'label-4aa53979-d71c-4614-8660-cd48aafe03bb']");
  public static final Target TXT_ESTATURA = Target.the(
          "Campo de texto donde se ingresa la estatura")
      .locatedBy("//input[@aria-labelledby = 'label-5048851b-8abb-4741-9f66-a90c11b7f132']");
  public static final Target RADIOBUTTON_NO_PRACTICAS_ALGUN_DEPORTE = Target.the(
          "Radiobutton opcion no como respuesta a la pregunta practicas algun deporte")
      .locatedBy("//div[@data-render-xpath = 'DeclaracionAsegurabilidad.bPracticaDeporte']//label[normalize-space()='No']");
  public static final Target SELECTOR_SEGURO_VIDA = Target.the(
          "Selector seguro de vida")
      .locatedBy("//input[@id = 'combo-cb167918-8d93-401b-9f00-ecab16b6fcfe']");
  public static final Target OPCION_LOS_DE_LEY_SEGURO_VIDA = Target.the(
          "Opcion los de ley seguro de vida")
      .locatedBy("//li[@id = 'opt-1']");
  public static final Target BTN_GENERAR_DOCUMENTOS = Target.the(
          "Boton Generar documentos")
      .locatedBy("//button[normalize-space()='Generar documentos']");
  public static final Target DOCUMENTOS_GENERADOS = Target.the(
          "Documentos generados")
      .locatedBy("//li[@class = 'ui-bizagi-document-upload-item']");
  public static final Target ENCABEZADO_CATEGORIA_RELACION_PATRIMONIAL_Y_REFERENCIAS_EDITAR_SOLICITANTE = Target.the(
          "Encabezado categoria Relacion patrimonial y referencias")
      .locatedBy("//a[@title = 'Relación Patrimonial y Referencias']");
  public static final Target BTN_ADICIONAR_REFERENCIAS = Target.the(
          "Boton agregar referencias")
      .locatedBy("//li[@title = 'Adicionar Referencias']");
  public static final Target SELECTOR_TIPO_REFERENCIA = Target.the(
          "Selector tipo referecia")
      .locatedBy("//input[@id = 'combo-fdb068ef-f4d4-4a2a-93ba-ae85f0d8f13d']");
  public static final Target OPCION_REFERENCIA_PERSONAL_TIPO_REFERENCIA = Target.the(
          "Opcion Referencia Personal en Selector tipo referecia")
      .locatedBy("//li[@id = 'opt-2']");
  public static final Target TXT_NOMBRE_REFERENCIA = Target.the(
          "Campo de texto donde se ingresa el nommbre completo de la referencia referecia")
      .locatedBy("//input[@aria-labelledby = 'label-02b312ac-797f-49c0-9438-823b802e1300']");
  public static final Target SELECTOR_RELACION_FILIAL = Target.the(
          "Selector relacion filial")
      .locatedBy("//input[@id = 'combo-10ee31f3-4390-498e-87d3-0c6a5297266e']");
  public static final Target OPCION_TIO_RELACION_FILIAL = Target.the(
          "Opcion Tio/a en selector relacion filial")
      .locatedBy("//li[@id = 'opt-6']");
  public static final Target TXT_DIRECCION_REFERENCIA = Target.the(
          "Campo de texto en el que se ingresa la direccion de la referencia")
      .locatedBy("//input[@aria-labelledby = 'label-d9a63fc5-4a71-45d1-a7fb-37d6932dad40']");
  public static final Target TXT_TELEFONO_REFERENCIA = Target.the(
          "Campo de texto donde se ingresa el telefono de la referencia")
      .locatedBy("//input[@aria-labelledby = 'label-500abf36-ca42-4dc5-b9cf-40d9b97a449d']");
  public static final Target TXT_CIUDAD_REFERENCIA = Target.the(
          "Campo de texto donde se ingresa la ciudad de la referencia")
      .locatedBy("//span[@class = 'ui-bizagi-render-control control-required ui-bizagi-cell-search']//input");
  public static final Target BTN_GUARDAR_REFERENCIA = Target.the(
          "Boton para guardar la referencia")
      .locatedBy("//div[@data-render-xpath = 'Referenciacion.Referencias']//li[@data-action= 'save']");



}
