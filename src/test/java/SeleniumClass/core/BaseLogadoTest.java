package SeleniumClass.core;

import SeleniumClass.pages.HomePage;
import SeleniumClass.pages.LoginPage;
import org.junit.Before;

public class BaseLogadoTest extends BaseTest {

    protected LoginPage loginPage;
    protected HomePage homePage;

    @Before
    public void realizarLogin() {
        loginPage = new LoginPage();

        loginPage.fazerLogin("admin", "123456");

        homePage = new HomePage();
        homePage.aguardarMensagemUsuarioLogado("✅ Admin logado");
    }
}