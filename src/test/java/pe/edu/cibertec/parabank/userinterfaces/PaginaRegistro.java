package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    public static final Target NOMBRE = Target.the("campo nombre")
            .located(By.id("customer.firstName"));

    public static final Target APELLIDO = Target.the("campo apellido")
            .located(By.id("customer.lastName"));

    public static final Target DIRECCION = Target.the("campo dirección")
            .located(By.id("customer.address.street"));

    public static final Target CIUDAD = Target.the("campo ciudad")
            .located(By.id("customer.address.city"));

    public static final Target ESTADO = Target.the("campo estado")
            .located(By.id("customer.address.state"));

    public static final Target CODIGO_POSTAL = Target.the("campo código postal")
            .located(By.id("customer.address.zipCode"));

    public static final Target TELEFONO = Target.the("campo teléfono")
            .located(By.id("customer.phoneNumber"));

    public static final Target SSN = Target.the("campo SSN")
            .located(By.id("customer.ssn"));

    public static final Target USUARIO = Target.the("campo usuario")
            .located(By.id("customer.username"));

    public static final Target CLAVE = Target.the("campo contraseña")
            .located(By.id("customer.password"));

    public static final Target CONFIRMACION = Target.the("campo confirmación de contraseña")
            .located(By.id("repeatedPassword"));

    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .located(By.cssSelector("input[value='Register']"));

    public static final Target TITULO_BIENVENIDA = Target.the("título de bienvenida")
            .located(By.cssSelector("#rightPanel h1.title"));

    public static final Target MENSAJE_EXITO = Target.the("mensaje de registro exitoso")
            .located(By.cssSelector("#rightPanel p"));

    public static final Target MENSAJES_ERROR = Target.the("mensajes de error del formulario")
            .located(By.cssSelector("span.error"));

    private PaginaRegistro() {
    }
}
