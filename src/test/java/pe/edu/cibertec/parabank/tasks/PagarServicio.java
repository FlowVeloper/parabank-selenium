package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.userinterfaces.MenuLateral;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PagarServicio implements Task {

    private final Beneficiario beneficiario;

    public PagarServicio(Beneficiario beneficiario) {
        this.beneficiario = beneficiario;
    }

    public static PagarServicio aBeneficiario(Beneficiario beneficiario) {
        return instrumented(PagarServicio.class, beneficiario);
    }

    @Override
    @Step("{0} realiza el pago de servicio")
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                WaitUntil.the(MenuLateral.BILL_PAY, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(MenuLateral.BILL_PAY),
                WaitUntil.the(PaginaPagoServicios.NOMBRE, isVisible()).forNoMoreThan(10).seconds(),
                EscribirSiHayValor.en(PaginaPagoServicios.NOMBRE, beneficiario.nombre()),
                EscribirSiHayValor.en(PaginaPagoServicios.DIRECCION, beneficiario.direccion()),
                EscribirSiHayValor.en(PaginaPagoServicios.CIUDAD, beneficiario.ciudad()),
                EscribirSiHayValor.en(PaginaPagoServicios.ESTADO, beneficiario.estado()),
                EscribirSiHayValor.en(PaginaPagoServicios.CODIGO_POSTAL, beneficiario.codigoPostal()),
                EscribirSiHayValor.en(PaginaPagoServicios.TELEFONO, beneficiario.telefono()),
                EscribirSiHayValor.en(PaginaPagoServicios.CUENTA, beneficiario.cuenta()),
                EscribirSiHayValor.en(PaginaPagoServicios.VERIFICACION_CUENTA, beneficiario.verificacionCuenta()),
                EscribirSiHayValor.en(PaginaPagoServicios.MONTO, beneficiario.monto()),
                SelectFromOptions.byVisibleText(cuentaPrincipal).from(PaginaPagoServicios.CUENTA_ORIGEN),
                WaitUntil.the(PaginaPagoServicios.BOTON_ENVIAR_PAGO, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(PaginaPagoServicios.BOTON_ENVIAR_PAGO)
        );
    }
}
