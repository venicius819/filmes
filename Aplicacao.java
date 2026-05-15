import java.util.Scanner;

import br.com.app.cinevault.calculos.SomadorDeDuracao;
import br.com.app.cinevault.modelos.Longa;
import br.com.app.cinevault.modelos.Producao;

public class Aplicacao {

    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);  // antes: leitor

        // --- Cadastro do Longa-Metragem ---
        Longa movieRecord = new Longa();               // antes: longa1

        System.out.println("Digite o título do filme:");
        movieRecord.setTitulo(inputReader.nextLine());

        System.out.println("Digite o nome do realizador (diretor):");
        movieRecord.setRealizador(inputReader.nextLine());

        System.out.println("Digite o ano de estreia do filme:");
        movieRecord.setAnoEstreia(Integer.parseInt(inputReader.nextLine().trim()));

        System.out.println("Digite a duração do filme em minutos:");
        movieRecord.setDuracaoTotal(Integer.parseInt(inputReader.nextLine().trim()));

        System.out.println("Quantos votos deseja registrar?");
        int totalVoteCount = Integer.parseInt(inputReader.nextLine().trim());  // antes: totalVotos
        for (int voteIndex = 0; voteIndex < totalVoteCount; voteIndex++) {    // antes: i
            System.out.println("Digite a nota do voto " + (voteIndex + 1) + ":");
            movieRecord.registraVoto(Double.parseDouble(inputReader.nextLine().trim()));
        }

        // --- Cadastro da Produção Seriada ---
        Producao seriesRecord = new Producao();        // antes: producao1

        System.out.println("Digite o título da série:");
        seriesRecord.setTitulo(inputReader.nextLine());

        System.out.println("Digite o ano de estreia da série:");
        seriesRecord.setAnoEstreia(Integer.parseInt(inputReader.nextLine().trim()));

        System.out.println("Digite o número de ciclos (temporadas):");
        seriesRecord.setNumeroDeCiclos(Integer.parseInt(inputReader.nextLine().trim()));

        System.out.println("Digite a quantidade de capítulos por ciclo:");
        seriesRecord.setCapitulosPorCiclo(Integer.parseInt(inputReader.nextLine().trim()));

        System.out.println("Digite a duração de cada capítulo em minutos:");
        seriesRecord.setMinutosPorCapitulo(Integer.parseInt(inputReader.nextLine().trim()));

        inputReader.close();

        // --- Exibição dos detalhes ---
        movieRecord.exibeDetalhes();
        seriesRecord.exibeDetalhes();

        System.out.println("Soma dos votos: " + movieRecord.getSomaNotas());
        System.out.println("Quantidade de votos: " + movieRecord.getQuantidadeVotos());
        System.out.println("Média dos votos: " + movieRecord.calculaMedia());

        // --- Somador de duração total ---
        SomadorDeDuracao durationAccumulator = new SomadorDeDuracao();  // antes: somador
        durationAccumulator.adicionaConteudo(movieRecord);
        durationAccumulator.adicionaConteudo(seriesRecord);
        System.out.println("Duração total acumulada: " + durationAccumulator.getDuracaoAcumulada() + " minutos");
    }
}
