package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.MenuLateral;
import pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferirFondos implements Task {

    private final String monto;

    public TransferirFondos(String monto) {
        this.monto = monto;
    }

    public static TransferirFondos porMonto(String monto) {
        return instrumented(TransferirFondos.class, monto);
    }

    @Override
    @Step("{0} transfiere #monto dólares de su cuenta principal a la nueva cuenta")
    public <T extends Actor> void performAs(T actor) {
        String cuentaOrigen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String cuentaDestino = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                WaitUntil.the(MenuLateral.TRANSFER_FUNDS, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(MenuLateral.TRANSFER_FUNDS),
                WaitUntil.the(PaginaTransferencia.MONTO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(monto).into(PaginaTransferencia.MONTO),
                SelectFromOptions.byVisibleText(cuentaOrigen).from(PaginaTransferencia.CUENTA_ORIGEN),
                SelectFromOptions.byVisibleText(cuentaDestino).from(PaginaTransferencia.CUENTA_DESTINO),
                WaitUntil.the(PaginaTransferencia.BOTON_TRANSFERIR, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(PaginaTransferencia.BOTON_TRANSFERIR),
                WaitUntil.the(PaginaTransferencia.TITULO_RESULTADO, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
