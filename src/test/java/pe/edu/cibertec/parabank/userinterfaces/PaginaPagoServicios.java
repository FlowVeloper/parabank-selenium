package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaPagoServicios {

    public static final Target NOMBRE = Target.the("campo nombre del beneficiario")
            .located(By.name("payee.name"));

    public static final Target DIRECCION = Target.the("campo dirección del beneficiario")
            .located(By.name("payee.address.street"));

    public static final Target CIUDAD = Target.the("campo ciudad del beneficiario")
            .located(By.name("payee.address.city"));

    public static final Target ESTADO = Target.the("campo estado del beneficiario")
            .located(By.name("payee.address.state"));

    public static final Target CODIGO_POSTAL = Target.the("campo código postal del beneficiario")
            .located(By.name("payee.address.zipCode"));

    public static final Target TELEFONO = Target.the("campo teléfono del beneficiario")
            .located(By.name("payee.phoneNumber"));

    public static final Target CUENTA = Target.the("campo número de cuenta del beneficiario")
            .located(By.name("payee.accountNumber"));

    public static final Target VERIFICACION_CUENTA = Target.the("campo verificación de cuenta")
            .located(By.name("verifyAccount"));

    public static final Target MONTO = Target.the("campo monto a pagar")
            .located(By.name("amount"));

    public static final Target CUENTA_ORIGEN = Target.the("selector de cuenta origen")
            .located(By.name("fromAccountId"));

    public static final Target BOTON_ENVIAR_PAGO = Target.the("botón Send Payment")
            .located(By.cssSelector("input[value='Send Payment']"));

    public static final Target TITULO_RESULTADO = Target.the("título de pago completado")
            .located(By.cssSelector("#billpayResult h1.title"));

    public static final Target MENSAJE_RESULTADO = Target.the("mensaje de confirmación del pago")
            .located(By.cssSelector("#billpayResult p"));

    public static Target mensajeDeError(String texto) {
        return Target.the("mensaje de error " + texto)
                .locatedBy("//*[contains(@class,'error') and contains(normalize-space(.),'{0}')]")
                .of(texto);
    }

    private PaginaPagoServicios() {
    }
}
