package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaAbrirCuenta {

    public static final Target TIPO_CUENTA = Target.the("selector de tipo de cuenta")
            .located(By.id("type"));

    public static final Target CUENTA_ORIGEN = Target.the("selector de cuenta origen")
            .located(By.id("fromAccountId"));

    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón Open New Account")
            .located(By.cssSelector("input[value='Open New Account']"));

    public static final Target TITULO_RESULTADO = Target.the("título de cuenta abierta")
            .located(By.cssSelector("#openAccountResult h1.title"));

    public static final Target NUEVA_CUENTA_ID = Target.the("número de la nueva cuenta")
            .located(By.id("newAccountId"));

    private PaginaAbrirCuenta() {
    }
}
