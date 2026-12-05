package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarCliente implements Task {

    private final Cliente cliente;

    public RegistrarCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public static RegistrarCliente conDatos(Cliente cliente) {
        return instrumented(RegistrarCliente.class, cliente);
    }

    @Override
    @Step("{0} registra al cliente en el formulario")
    public <T extends Actor> void performAs(T actor) {
        System.out.println("Usuario generado para registro: " + cliente.usuario());
        actor.remember(ClavesMemoria.USUARIO, cliente.usuario());

        actor.attemptsTo(
                WaitUntil.the(PaginaRegistro.NOMBRE, isVisible()).forNoMoreThan(10).seconds(),
                EscribirSiHayValor.en(PaginaRegistro.NOMBRE, cliente.nombre()),
                EscribirSiHayValor.en(PaginaRegistro.APELLIDO, cliente.apellido()),
                EscribirSiHayValor.en(PaginaRegistro.DIRECCION, cliente.direccion()),
                EscribirSiHayValor.en(PaginaRegistro.CIUDAD, cliente.ciudad()),
                EscribirSiHayValor.en(PaginaRegistro.ESTADO, cliente.estado()),
                EscribirSiHayValor.en(PaginaRegistro.CODIGO_POSTAL, cliente.codigoPostal()),
                EscribirSiHayValor.en(PaginaRegistro.TELEFONO, cliente.telefono()),
                EscribirSiHayValor.en(PaginaRegistro.SSN, cliente.ssn()),
                EscribirSiHayValor.en(PaginaRegistro.USUARIO, cliente.usuario()),
                EscribirSiHayValor.en(PaginaRegistro.CLAVE, cliente.clave()),
                EscribirSiHayValor.en(PaginaRegistro.CONFIRMACION, cliente.confirmacion()),
                WaitUntil.the(PaginaRegistro.BOTON_REGISTRAR, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(PaginaRegistro.BOTON_REGISTRAR)
        );
    }
}
