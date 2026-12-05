package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElMensajeDeBienvenida;
import pe.edu.cibertec.parabank.questions.LosErroresDeRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

public class RegistroStepDefinitions {

    @When("completa el formulario de registro con los datos:")
    public void completaElFormularioDeRegistroConLosDatos(Cliente cliente) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarCliente.conDatos(cliente)
        );
    }

    @Then("ve el título de bienvenida con el usuario generado")
    public void veElTituloDeBienvenidaConElUsuarioGenerado() {
        String usuario = theActorInTheSpotlight().recall(ClavesMemoria.USUARIO);
        theActorInTheSpotlight().should(
                seeThat("el título de bienvenida", ElMensajeDeBienvenida.titulo(), equalTo("Welcome " + usuario))
        );
    }

    @And("ve el mensaje de registro {string}")
    public void veElMensajeDeRegistro(String mensajeEsperado) {
        theActorInTheSpotlight().should(
                seeThat("el mensaje de registro exitoso", ElMensajeDeBienvenida.descripcion(), equalTo(mensajeEsperado))
        );
    }

    @Then("ve el mensaje de error de registro {string}")
    public void veElMensajeDeErrorDeRegistro(String mensajeError) {
        theActorInTheSpotlight().should(
                seeThat("los mensajes de error del formulario", LosErroresDeRegistro.textos(), hasItem(mensajeError))
        );
    }
}
