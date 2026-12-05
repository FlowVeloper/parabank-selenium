package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.MenuLateral;
import pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElSaldoDeLaCuenta {

    public static Question<BigDecimal> nueva() {
        return actor -> {
            String numeroCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
            actor.attemptsTo(
                    WaitUntil.the(MenuLateral.ACCOUNTS_OVERVIEW, isClickable()).forNoMoreThan(10).seconds(),
                    Click.on(MenuLateral.ACCOUNTS_OVERVIEW),
                    WaitUntil.the(PaginaResumenCuentas.saldoDeCuenta(numeroCuenta), isVisible()).forNoMoreThan(10).seconds()
            );
            String saldoTexto = Text.of(PaginaResumenCuentas.saldoDeCuenta(numeroCuenta))
                    .answeredBy(actor)
                    .replace("$", "")
                    .replace(",", "")
                    .trim();
            return new BigDecimal(saldoTexto);
        };
    }

    private ElSaldoDeLaCuenta() {
    }
}
