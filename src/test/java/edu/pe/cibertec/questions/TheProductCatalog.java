package edu.pe.cibertec.questions;


import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class TheProductCatalog {

    private static final Target INVENTORY_CONTAINER =
            Target.the("inventory container").locatedBy(".inventory_list");

    public static Question<Boolean> isDisplayed(){
        return  actor -> INVENTORY_CONTAINER.resolveFor(actor).isVisible();
    }

}
