package SeleniumClass.tests;

import SeleniumClass.core.BaseTest;
import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.HomePage;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private HomePage homePage;
    

    @Before
    public void instanciarTeste() {
        loginPage = new LoginPage();
        homePage = new HomePage();
        
    }

    @Test
    public void deveFazerLoginComSucesso() {
        loginPage.fazerLogin("admin", "123456");

        assertTrue(homePage.usuarioEstaNaHome());
        assertEquals("✅ Admin logado", homePage.obterInfoLogadoNaHome());
    }

    @Test
    public void naoDeveFazerLoginComSenhaIncorreta() {
        loginPage.fazerLogin("admin", "senhaErrada");

        assertTrue(loginPage.mensagemErroEstaVisivel());
        assertEquals("❌ Usuário ou senha inválidos. Use admin / 123456", loginPage.obterMensagemErroLogin());
    }

    @Test
    public void naoDeveFazerLoginComUsuarioIncorreto() {
        loginPage.fazerLogin("usuarioErrado", "123456");

        assertTrue(loginPage.mensagemErroEstaVisivel());
        assertEquals("❌ Usuário ou senha inválidos. Use admin / 123456", loginPage.obterMensagemErroLogin());
        assertTrue(loginPage.usuarioEstaNaPagLogin());
    }

    @Test
    public void naoDeveFazerLoginComCamposVazios() {
        loginPage.fazerLogin("", "");

        assertTrue(loginPage.mensagemErroEstaVisivel());
        assertEquals("❌ Usuário ou senha inválidos. Use admin / 123456", loginPage.obterMensagemErroLogin());
        assertTrue(loginPage.usuarioEstaNaPagLogin());
    }

    @Test
    public void naoDeveAcessarHomeSemLogin() {
        homePage.clicarHome();

        assertEquals("⚠️ É necessário estar logado para acessar esta página. Faça login.", loginPage.obterMensagemErroAcessoNegado());
        assertTrue(loginPage.usuarioEstaNaPagLogin());
    }

    @Test
    public void naoDeveAcessarCadastroSemLogin() {
    homePage.clicarCadastroSemEsperarTela();

    assertEquals(
        "⚠️ É necessário estar logado para acessar esta página. Faça login.",
        loginPage.obterMensagemErroAcessoNegado()
    );

    assertTrue(loginPage.usuarioEstaNaPagLogin());
}
}