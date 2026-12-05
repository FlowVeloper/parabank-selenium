package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElResultadoDeOperacion;
import pe.edu.cibertec.parabank.questions.ElSaldoDeLaCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirNuevaCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.ObtenerCuentaPrincipal;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class CuentasStepDefinitions {

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esUnClienteRegistradoEnParaBank(Actor actor) {
        Cliente nuevoCliente = new Cliente(
                "Ana", "Torres", "Av. Arequipa 456", "Lima", "Lima", "15001",
                "999888777", "123-45-6789", DatosDePrueba.usuarioAleatorio(),
                "Cibertec2026", "Cibertec2026"
        );
        actor.attemptsTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conDatos(nuevoCliente),
                ObtenerCuentaPrincipal.delResumen()
        );
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipoCuenta) {
        theActorInTheSpotlight().attemptsTo(
                AbrirNuevaCuenta.deTipo(tipoCuenta)
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        if ("Account Opened!".equals(mensajeEsperado)) {
            theActorInTheSpotlight().should(
                    seeThat("el título de apertura de cuenta", ElResultadoDeOperacion.tituloApertura(), equalTo(mensajeEsperado))
            );
            BigDecimal saldoInicial = ElSaldoDeLaCuenta.nueva().answeredBy(theActorInTheSpotlight());
            theActorInTheSpotlight().remember(ClavesMemoria.SALDO_INICIAL, saldoInicial);
        } else {
            theActorInTheSpotlight().should(
                    seeThat("el título de transferencia", ElResultadoDeOperacion.tituloTransferencia(), equalTo(mensajeEsperado))
            );
        }
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolaresDeSuCuentaPrincipalALaNuevaCuenta(String monto) {
        theActorInTheSpotlight().attemptsTo(
                TransferirFondos.porMonto(monto)
        );
    }

    @And("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieronDeSuCuentaPrincipalALaNuevaCuenta(String montoFormateado) {
        String cuentaOrigen = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String cuentaDestino = theActorInTheSpotlight().recall(ClavesMemoria.NUEVA_CUENTA);

        theActorInTheSpotlight().should(
                seeThat("el detalle contiene el monto", ElResultadoDeOperacion.detalleTransferencia(), containsString(montoFormateado)),
                seeThat("el detalle contiene la cuenta origen", ElResultadoDeOperacion.detalleTransferencia(), containsString("#" + cuentaOrigen)),
                seeThat("el detalle contiene la cuenta destino", ElResultadoDeOperacion.detalleTransferencia(), containsString("#" + cuentaDestino))
        );
    }

    @And("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaEnElResumenDeCuentasDeberiaAumentarEn(String incrementoStr) {
        BigDecimal saldoInicial = theActorInTheSpotlight().recall(ClavesMemoria.SALDO_INICIAL);
        BigDecimal incremento = new BigDecimal(incrementoStr.replace("$", "").replace(",", "").trim());
        BigDecimal saldoEsperado = saldoInicial.add(incremento);
        BigDecimal saldoActual = ElSaldoDeLaCuenta.nueva().answeredBy(theActorInTheSpotlight());

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(saldoActual).isEqualTo(saldoEsperado)
        );
    }
}
