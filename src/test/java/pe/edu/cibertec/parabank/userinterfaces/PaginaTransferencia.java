package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaTransferencia {

    public static final Target MONTO = Target.the("campo monto a transferir")
            .located(By.id("amount"));

    public static final Target CUENTA_ORIGEN = Target.the("selector de cuenta origen")
            .located(By.id("fromAccountId"));

    public static final Target CUENTA_DESTINO = Target.the("selector de cuenta destino")
            .located(By.id("toAccountId"));

    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .located(By.cssSelector("input[value='Transfer']"));

    public static final Target TITULO_RESULTADO = Target.the("título de transferencia completada")
            .located(By.cssSelector("#showResult h1.title"));

    public static final Target MENSAJE_DETALLE = Target.the("detalle de la transferencia")
            .located(By.cssSelector("#showResult p"));

    private PaginaTransferencia() {
    }
}
