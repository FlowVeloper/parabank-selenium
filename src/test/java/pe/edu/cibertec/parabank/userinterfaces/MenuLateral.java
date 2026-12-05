package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MenuLateral {

    public static final Target ACCOUNTS_OVERVIEW = Target.the("enlace Accounts Overview")
            .located(By.cssSelector("a[href*='overview.htm']"));

    public static final Target OPEN_NEW_ACCOUNT = Target.the("enlace Open New Account")
            .located(By.cssSelector("a[href*='openaccount.htm']"));

    public static final Target TRANSFER_FUNDS = Target.the("enlace Transfer Funds")
            .located(By.cssSelector("a[href*='transfer.htm']"));

    public static final Target BILL_PAY = Target.the("enlace Bill Pay")
            .located(By.cssSelector("a[href*='billpay.htm']"));

    private MenuLateral() {
    }
}
