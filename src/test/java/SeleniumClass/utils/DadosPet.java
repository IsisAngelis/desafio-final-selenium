package SeleniumClass.utils;

import java.util.concurrent.ThreadLocalRandom;

public class DadosPet {

    private static final String[] NOMES_PET = {
            "Rex",
            "Thor",
            "Bob",
            "Max",
            "Toby",
            "Luna",
            "Mel",
            "Nina",
            "Simba",
            "Billy"
    };

    private static final String[] NOMES_DONO = {
            "Isis",
            "Fabiano",
            "Maria Silva",
            "João Souza",
            "Ana Clara",
            "Pedro Henrique",
            "Carla Mendes",
            "Lucas Oliveira"
    };

    private static final String[] ESPECIES = {
            "Cachorro",
            "Gato",
            "Ave",
            "Roedor"
    };

    public static String gerarNomePet() {
        int indice = ThreadLocalRandom.current().nextInt(NOMES_PET.length);
        return NOMES_PET[indice];
    }

    public static String gerarNomePetUnico() {
        return gerarNomePet() + "-" + System.currentTimeMillis();
    }

    public static String gerarNomeDono() {
        int indice = ThreadLocalRandom.current().nextInt(NOMES_DONO.length);
        return NOMES_DONO[indice];
    }

    public static String gerarNomeDonoUnico() {
        return gerarNomeDono() + " " + System.currentTimeMillis();
    }

    public static String gerarEspecie() {
        int indice = ThreadLocalRandom.current().nextInt(ESPECIES.length);
        return ESPECIES[indice];
    }
}