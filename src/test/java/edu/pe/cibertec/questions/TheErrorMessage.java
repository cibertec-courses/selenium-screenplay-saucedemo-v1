package edu.pe.cibertec.questions;

import edu.pe.cibertec.ui.LoginPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TheErrorMessage {
    public static Question<String> displayed() {
        return actor -> {
            LoginPage.ERROR_MESSAGE.resolveFor(actor).waitUntilVisible();
            return  LoginPage.ERROR_MESSAGE.resolveFor(actor).getText();
        };
    }
}
