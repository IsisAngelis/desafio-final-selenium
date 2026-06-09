package SeleniumClass.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class CadastroPage extends BasePage {

    private By campoNomeDoPet = By.id("pet-name");
    private By campoNomeDono = By.id("pet-owner");
    private By selectEspecie = By.id("pet-species");
    private By campoIdade= By.id("pet-age");
    private By campoObservacoesClinicas = By.id("pet-notes");
    private By checkboxVacinacao = By.id("pet-vaccinated");
    private By botaoSalvarCadastro = By.id("save-pet-button");
    private By botaoLimparCadastro = By.id("clear-form-button");
    private By mensagemSucessoCadastro = By.id("pet-success");
    //private By paginaCadastroAtiva = By.cssSelector("#register-page.page.active");

       public void preencherNomeDoPet(String nomeDoPet) {
        escrever(campoNomeDoPet, nomeDoPet);
    }

    public void preencherNomeDono(String nomeDono) {
        escrever(campoNomeDono, nomeDono);
    }

    public void selecionarEspecie(String especie) {
    Select select = new Select(esperarElemento(selectEspecie));
    select.selectByValue(especie);
    }

    public void preencherIdade(String idade) {
        escrever(campoIdade, idade);
    }

    public void preencherObservacoesClinicas(String observacoes) {
        escrever(campoObservacoesClinicas, observacoes);
    }

    public void marcarVacinacao() {
        clicar(checkboxVacinacao);
    }

    public void clicarSalvarCadastro() {
        clicar(botaoSalvarCadastro);
    }

    public void clicarLimparCadastro() {
        clicar(botaoLimparCadastro);
    }

    public void aguardarTelaCadastroCarregar() {
        esperarPaginaAtiva("register-page");
        esperarElementoClicavel(campoNomeDoPet);
    }
    public String obterPaginaAtual() {
        return obterPaginaAtiva();
    }

    public String obterMensagemSucessoCadastro() {
        return obterTexto(mensagemSucessoCadastro);
    }

    public void aguardarMensagemSucessoCadastro(String mensagemEsperada) {
        esperarTextoAparecer(mensagemSucessoCadastro, mensagemEsperada);
    }

}
    
