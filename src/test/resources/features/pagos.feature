@pagos
Feature: Pago de servicios en ParaBank

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Pago exitoso de servicios desde la cuenta principal
    When realiza el pago de servicio al beneficiario:
      | nombre             | <beneficiario> |
      | direccion          | Av. Pardo 200  |
      | ciudad             | Lima           |
      | estado             | Lima           |
      | codigoPostal       | 15001          |
      | telefono           | 987654321      |
      | cuenta             | 12345          |
      | verificacionCuenta | 12345          |
      | monto              | <monto>        |
    Then debería ver el título de pago "Bill Payment Complete"
    And debería ver el mensaje de pago exitoso para "<beneficiario>" por "<monto>" desde su cuenta principal

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones @regresion
  Scenario: Cuentas que no coinciden al realizar un pago de servicio
    When realiza el pago de servicio al beneficiario:
      | nombre             | Enel          |
      | direccion          | Av. Pardo 200 |
      | ciudad             | Lima          |
      | estado             | Lima          |
      | codigoPostal       | 15001         |
      | telefono           | 987654321     |
      | cuenta             | 12345         |
      | verificacionCuenta | 99999         |
      | monto              | 50            |
    Then debería ver el mensaje de error de pago "The account numbers do not match."
