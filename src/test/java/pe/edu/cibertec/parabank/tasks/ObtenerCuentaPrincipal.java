package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.MenuLateral;
import pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ObtenerCuentaPrincipal implements Task {

    public static ObtenerCuentaPrincipal delResumen() {
        return instrumented(ObtenerCuentaPrincipal.class);
    }

    @Override
    @Step("{0} consulta su cuenta principal en Accounts Overview")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(MenuLateral.ACCOUNTS_OVERVIEW, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(MenuLateral.ACCOUNTS_OVERVIEW),
                WaitUntil.the(PaginaResumenCuentas.PRIMERA_CUENTA, isVisible()).forNoMoreThan(10).seconds()
        );
        String cuentaPrincipal = Text.of(PaginaResumenCuentas.PRIMERA_CUENTA).answeredBy(actor).trim();
        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);
    }
}
