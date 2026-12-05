package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaAbrirCuenta;
import pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElResultadoDeOperacion {

    public static Question<String> tituloApertura() {
        return textoDe(PaginaAbrirCuenta.TITULO_RESULTADO);
    }

    public static Question<String> tituloTransferencia() {
        return textoDe(PaginaTransferencia.TITULO_RESULTADO);
    }

    public static Question<String> detalleTransferencia() {
        return textoDe(PaginaTransferencia.MENSAJE_DETALLE);
    }

    private static Question<String> textoDe(Target target) {
        return actor -> {
            actor.attemptsTo(WaitUntil.the(target, isVisible()).forNoMoreThan(10).seconds());
            return Text.of(target).answeredBy(actor).trim();
        };
    }

    private ElResultadoDeOperacion() {
    }
}
