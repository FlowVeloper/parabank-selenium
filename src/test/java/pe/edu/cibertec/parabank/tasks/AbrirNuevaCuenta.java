package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.MenuLateral;
import pe.edu.cibertec.parabank.userinterfaces.PaginaAbrirCuenta;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirNuevaCuenta implements Task {

    private final String tipoCuenta;

    public AbrirNuevaCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public static AbrirNuevaCuenta deTipo(String tipoCuenta) {
        return instrumented(AbrirNuevaCuenta.class, tipoCuenta);
    }

    @Override
    @Step("{0} abre una nueva cuenta de tipo #tipoCuenta")
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                WaitUntil.the(MenuLateral.OPEN_NEW_ACCOUNT, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(MenuLateral.OPEN_NEW_ACCOUNT),
                WaitUntil.the(PaginaAbrirCuenta.TIPO_CUENTA, isVisible()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText(tipoCuenta).from(PaginaAbrirCuenta.TIPO_CUENTA),
                WaitUntil.the(PaginaAbrirCuenta.CUENTA_ORIGEN, isVisible()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText(cuentaPrincipal).from(PaginaAbrirCuenta.CUENTA_ORIGEN),
                WaitUntil.the(PaginaAbrirCuenta.BOTON_ABRIR_CUENTA, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(PaginaAbrirCuenta.BOTON_ABRIR_CUENTA),
                WaitUntil.the(PaginaAbrirCuenta.NUEVA_CUENTA_ID, isVisible()).forNoMoreThan(10).seconds()
        );

        String nuevaCuenta = Text.of(PaginaAbrirCuenta.NUEVA_CUENTA_ID).answeredBy(actor).trim();
        actor.remember(ClavesMemoria.NUEVA_CUENTA, nuevaCuenta);
    }
}
