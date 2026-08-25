#language: es

Característica: como analista de pruebas requiero validar la funcionalidad de la radicacion CET
  para llevar a cabo una radicacion en el proceso FinanFast - Vehículo CET

  @cet
  Escenario: realizar radicacion CET de solicitud de credito de vehiculo
    Dado que se ingresa a la pagina web
    Cuando se realiza el inicio de sesion cet
    Y se realiza una radicacion cet
    Entonces se valida que se completo la radicacion cet
