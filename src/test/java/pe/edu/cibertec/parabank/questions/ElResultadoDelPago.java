package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios;

import java.util.Collection;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElResultadoDelPago {

    public static Question<String> titulo() {
        return textoDe(PaginaPagoServicios.TITULO_RESULTADO);
    }

    public static Question<String> mensaje() {
        return textoDe(PaginaPagoServicios.MENSAJE_RESULTADO);
    }

    public static Question<String> error(String texto) {
        return textoDe(PaginaPagoServicios.mensajeDeError(texto));
    }

    private static Question<String> textoDe(Target target) {
        return actor -> {
            actor.attemptsTo(WaitUntil.the(target, isVisible()).forNoMoreThan(10).seconds());
            return Text.of(target).answeredBy(actor).trim();
        };
    }

    private ElResultadoDelPago() {
    }
}
