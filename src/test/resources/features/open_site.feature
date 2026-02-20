# language: es

Característica: Abrir y verificar la página principal de Banistmo

  Como usuario
  Quiero abrir la página principal de Banistmo
  Para comprobar que el título contiene el texto esperado

Escenario: Abrir la página y comprobar el título
  Dado que el usuario abre la página principal de Banistmo
  Cuando el usuario revisa el título de la página
  Entonces el título debe contener "Banistmo"
