package SeleniumClass.core;

import org.junit.After;
import org.junit.Before;

public class BaseTest {

    protected final String URL = "file:///C:/Users/isish/Downloads/desafio_final_selenium_java.html";

    @Before
    public void abrirAplicacao() {
        DriverFactory.getDriver().get(URL);
    }

    @After
    public void fecharAplicacao() throws InterruptedException {
        Thread.sleep(4000);
        DriverFactory.quitDriver();
    }
}