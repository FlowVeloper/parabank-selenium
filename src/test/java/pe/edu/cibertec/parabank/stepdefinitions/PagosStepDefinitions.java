package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElResultadoDelPago;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

public class PagosStepDefinitions {

    @When("realiza el pago de servicio al beneficiario:")
    public void realizaElPagoDeServicioAlBeneficiario(Beneficiario beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                PagarServicio.aBeneficiario(beneficiario)
        );
    }

    @Then("debería ver el título de pago {string}")
    public void deberiaVerElTituloDePago(String tituloEsperado) {
        theActorInTheSpotlight().should(
                seeThat("el título del pago", ElResultadoDelPago.titulo(), equalTo(tituloEsperado))
        );
    }

    @And("debería ver el mensaje de pago exitoso para {string} por {string} desde su cuenta principal")
    public void deberiaVerElMensajeDePagoExitoso(String beneficiario, String monto) {
        String cuentaPrincipal = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String montoFormateado = new BigDecimal(monto).setScale(2, RoundingMode.HALF_UP).toPlainString();
        String mensajeEsperado = String.format(
                "Bill Payment to %s in the amount of $%s from account %s was successful.",
                beneficiario, montoFormateado, cuentaPrincipal
        );

        theActorInTheSpotlight().should(
                seeThat("el mensaje de confirmación del pago", ElResultadoDelPago.mensaje(), equalTo(mensajeEsperado))
        );
    }

    @Then("debería ver el mensaje de error de pago {string}")
    public void deberiaVerElMensajeDeErrorDePago(String mensajeError) {
        theActorInTheSpotlight().should(
                seeThat("el mensaje de error de Bill Pay", ElResultadoDelPago.error(mensajeError), equalTo(mensajeError))
        );
    }
}
