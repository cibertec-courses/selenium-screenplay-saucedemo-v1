package edu.pe.cibertec.ui;


import org.openqa.selenium.By;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final String URL = "https://www.saucedemo.com/";

    public static final Target USERNAME_FIELD = Target.the("username field").located(By.id("user-name"));

    public static final Target PASSWORD_FIELD = Target.the("password field").located(By.name("password"));

    public static final Target LOGIN_BUTTON = Target.the("login button").located(By.xpath("//*[@id='login-button']"));

    public static final Target ERROR_MESSAGE = Target.the("error message field").locatedBy("[data-test='error']");

}
