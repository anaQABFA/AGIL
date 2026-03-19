#language: es

Característica: como analista de pruebas requiero validar la funcionalidad de inicio de sesion
  para llevar a cabo el logueo en la aplicacion

  @prueba
  Escenario: realizar Inicio de sesion en la pagina de agil
    Dado que se ingresa a la pagina web
    Cuando se realiza el inicio de sesion
    Entonces se valida que se muestre la pagina principal
