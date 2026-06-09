package SeleniumClass.pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private By infoLogado = By.id("user-status");
    private By botaoHome = By.id("nav-home");
    private By botaoCadastro = By.id("nav-register");
   

    public boolean usuarioEstaNaHome() {
        return elementoEstaVisivel(infoLogado);
    }

    public void clicarHome() {
        clicar(botaoHome);
    }

    public CadastroPage clicarParaTelaCadastro() {
    clicar(botaoCadastro);
    CadastroPage cadastroPage = new CadastroPage();
    cadastroPage.aguardarTelaCadastroCarregar();
    return cadastroPage;
    }

    public void aguardarMensagemUsuarioLogado(String mensagemEsperada) {
        esperarTextoAparecer(infoLogado, mensagemEsperada);
    }

    public String obterInfoLogadoNaHome() {
        return obterTexto(infoLogado);
    }

    public void clicarCadastroSemEsperarTela() {
    clicar(botaoCadastro);
    }
}