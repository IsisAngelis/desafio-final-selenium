package SeleniumClass.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private By campoUsuario = By.id("login-username");
    private By campoSenha = By.id("login-password");
    private By botaoEntrar = By.id("login-submit");
    private By mensagemErroLogin = By.id("login-error");
    private By mensagemErroAcessoNegado = By.id("login-global-error");
    private By deslogado = By.id("user-status");

    public void preencherUsuario(String usuario) {
        escrever(campoUsuario, usuario);
    }

    public void preencherSenha(String senha) {
        escrever(campoSenha, senha);
    }

    public void clicarEntrar() {
        clicar(botaoEntrar);
    }

    public void fazerLogin(String usuario, String senha) {
        preencherUsuario(usuario);
        preencherSenha(senha);
        clicarEntrar();
    }

    public String obterMensagemErroLogin() {
        return obterTexto(mensagemErroLogin);
    }

    public String obterMensagemErroAcessoNegado() {
        return obterTexto(mensagemErroAcessoNegado);
    }

    public boolean mensagemErroEstaVisivel() {
        return elementoEstaVisivel(mensagemErroLogin);
    }

    public boolean usuarioEstaNaPagLogin() {
        return elementoEstaVisivel(deslogado);
    }
}