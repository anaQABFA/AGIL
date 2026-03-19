#language: es

Característica: como analista de pruebas requiero validar la funcionalidad de la radicacion en la pagina de agil
  para llevar a cabo una radicacion basica

  @prueba
  Escenario: realizar Inicio de sesion en la pagina de agil
    Dado que se ingresa a la pagina web
    Cuando se realiza el inicio de sesion
    Y se realiza una radicacion basica
    Entonces se valida que complete la radicacion
