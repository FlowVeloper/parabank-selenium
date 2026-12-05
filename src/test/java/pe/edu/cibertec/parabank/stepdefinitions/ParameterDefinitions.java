package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    @DataTableType
    public Cliente cliente(DataTable dataTable) {
        Map<String, String> datos = new HashMap<>();
        for (List<String> fila : dataTable.cells()) {
            datos.put(fila.get(0), fila.get(1));
        }

        String usuario = datos.get("usuario");
        if ("<aleatorio>".equalsIgnoreCase(usuario)) {
            usuario = DatosDePrueba.usuarioAleatorio();
        }
        return new Cliente(
                datos.get("nombre"),
                datos.get("apellido"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("ssn"),
                usuario,
                datos.get("clave"),
                datos.get("confirmacion")
        );
    }

    @DataTableType
    public Beneficiario beneficiario(DataTable dataTable) {
        Map<String, String> datos = new HashMap<>();
        for (List<String> fila : dataTable.cells()) {
            datos.put(fila.get(0), fila.get(1));
        }
        return new Beneficiario(
                datos.get("nombre"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("cuenta"),
                datos.get("verificacionCuenta"),
                datos.get("monto")
        );
    }
}
