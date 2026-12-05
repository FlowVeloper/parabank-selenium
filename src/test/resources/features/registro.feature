@registro
Feature: Registro de nuevos clientes en ParaBank

  Background:
    Given que Ana está en la página principal de ParaBank
    And elige la opción de registrarse

  @smoke
  Scenario: Registro exitoso de un nuevo cliente
    When completa el formulario de registro con los datos:
      | nombre       | Brayan       |
      | apellido     | Quispe       |
      | direccion    | Av. Lima 123 |
      | ciudad       | Lima         |
      | estado       | Lima         |
      | codigoPostal | 15001        |
      | telefono     | 987654321    |
      | ssn          | 123-45-6789  |
      | usuario      | <aleatorio>  |
      | clave        | Cibertec2026 |
      | confirmacion | Cibertec2026 |
    Then ve el título de bienvenida con el usuario generado
    And ve el mensaje de registro "Your account was created successfully. You are now logged in."

  @validaciones @regresion
  Scenario Outline: Validaciones del formulario de registro
    When completa el formulario de registro con los datos:
      | nombre       | <nombre>       |
      | apellido     | Quispe         |
      | direccion    | Av. Lima 123   |
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 987654321      |
      | ssn          | <ssn>          |
      | usuario      | <aleatorio>    |
      | clave        | Cibertec2026   |
      | confirmacion | <confirmacion> |
    Then ve el mensaje de error de registro "<mensajeError>"

    Examples:
      | nombre | ssn         | confirmacion | mensajeError                         |
      |        | 123-45-6789 | Cibertec2026 | First name is required.              |
      | Brayan |             | Cibertec2026 | Social Security Number is required.  |
      | Brayan | 123-45-6789 | OtraClave999 | Passwords did not match.             |
