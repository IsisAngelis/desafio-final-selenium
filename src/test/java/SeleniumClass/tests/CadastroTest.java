package SeleniumClass.tests;

import SeleniumClass.core.BaseLogadoTest;
import SeleniumClass.pages.CadastroPage;
import SeleniumClass.utils.DadosPet;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;


public class CadastroTest extends BaseLogadoTest {

    private CadastroPage cadastroPage;


    @Before
    public void acessarTelaCadastro() throws InterruptedException{
        Thread.sleep(1000);
        cadastroPage = homePage.clicarParaTelaCadastro();
    }

    @Test
    public void realizarCadastroPetComSucesso() {
        String nomePet = DadosPet.gerarNomePetUnico();
        String nomeDono = DadosPet.gerarNomeDonoUnico();
        String especie = DadosPet.gerarEspecie();

        cadastroPage.preencherNomeDoPet(nomePet);
        cadastroPage.preencherNomeDono(nomeDono);
        cadastroPage.selecionarEspecie(especie);
        cadastroPage.preencherIdade("5");
        cadastroPage.marcarVacinacao();
        cadastroPage.clicarSalvarCadastro();
        cadastroPage.aguardarMensagemSucessoCadastro("✅ Pet cadastrado com sucesso!");
        assertEquals("✅ Pet cadastrado com sucesso!", cadastroPage.obterMensagemSucessoCadastro());
    }
}