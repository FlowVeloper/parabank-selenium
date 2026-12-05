package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaResumenCuentas {

    public static final Target PRIMERA_CUENTA = Target.the("número de la cuenta principal")
            .located(By.cssSelector("#accountTable tbody tr:first-child td:first-child a"));

    public static Target saldoDeCuenta(String numeroCuenta) {
        return Target.the("saldo de la cuenta " + numeroCuenta)
                .locatedBy("//table[@id='accountTable']//tr[td/a[text()='{0}']]/td[2]")
                .of(numeroCuenta);
    }

    private PaginaResumenCuentas() {
    }
}
