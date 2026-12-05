package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

import java.util.Collection;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LosErroresDeRegistro {

    public static Question<Collection<String>> textos() {
        return actor -> {
            actor.attemptsTo(WaitUntil.the(PaginaRegistro.MENSAJES_ERROR, isVisible()).forNoMoreThan(10).seconds());
            return Text.ofEach(PaginaRegistro.MENSAJES_ERROR).answeredBy(actor);
        };
    }

    private LosErroresDeRegistro() {
    }
}
