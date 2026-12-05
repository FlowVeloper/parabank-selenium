package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElMensajeDeBienvenida {

    public static Question<String> titulo() {
        return actor -> {
            actor.attemptsTo(WaitUntil.the(PaginaRegistro.TITULO_BIENVENIDA, isVisible()).forNoMoreThan(10).seconds());
            return Text.of(PaginaRegistro.TITULO_BIENVENIDA).answeredBy(actor).trim();
        };
    }

    public static Question<String> descripcion() {
        return actor -> {
            actor.attemptsTo(WaitUntil.the(PaginaRegistro.MENSAJE_EXITO, isVisible()).forNoMoreThan(10).seconds());
            return Text.of(PaginaRegistro.MENSAJE_EXITO).answeredBy(actor).trim();
        };
    }

    private ElMensajeDeBienvenida() {
    }
}
