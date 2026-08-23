import java.util.Scanner;

// 1. A INTERFACE (A "Estratégia" Geral)
interface CalculoImposto {
    double calcular(double valor);
}

// 2. AS CLASSES CONCRETAS (Novas estratégias adicionadas!)
class ImpostoSaoPaulo implements CalculoImposto {
    @Override
    public double calcular(double valor) { return valor * 0.18; } // 18%
}

class ImpostoRioJaneiro implements CalculoImposto {
    @Override
    public double calcular(double valor) { return valor * 0.12; } // 12%
}

class ImpostoCeara implements CalculoImposto {
    @Override
    public double calcular(double valor) { return valor * 0.07; } // 7%
}

class ImpostoMinasGerais implements CalculoImposto {
    @Override
    public double calcular(double valor) { return valor * 0.15; } // 15%
}

// 3. O CONTEXTO
class GeradorNotaFiscal {
    private CalculoImposto algoritmoCalculo;

    public void setEstrategia(CalculoImposto algoritmoCalculo) {
        this.algoritmoCalculo = algoritmoCalculo;
    }

    public double processarVenda(double valorTotal) {
        if (algoritmoCalculo == null) {
            throw new IllegalStateException("Nenhuma estratégia definida!");
        }
        return algoritmoCalculo.calcular(valorTotal);
    }
}

// 4. A CLASSE PRINCIPAL (Agora interativa)
public class Main {
    public static void main(String[] args) {
        // O Scanner serve para ler o que você digita no terminal
        Scanner leitor = new Scanner(System.in);
        GeradorNotaFiscal gerador = new GeradorNotaFiscal();

        System.out.println("--- SISTEMA DE VENDAS INTERATIVO ---");

        // 1. Pergunta o valor da venda
        System.out.print("Digite o valor da venda: R$ ");
        double valorVenda = leitor.nextDouble();

        // 2. Pergunta o estado
        System.out.println("\nEscolha o estado destino:");
        System.out.println("SP - São Paulo");
        System.out.println("RJ - Rio de Janeiro");
        System.out.println("CE - Ceará");
        System.out.println("MG - Minas Gerais");
        System.out.print("Digite a sigla: ");
        String estado = leitor.next().toUpperCase(); // Transforma em maiúsculo automaticamente

        // 3. Define a estratégia com base na escolha
        switch (estado) {
            case "SP":
                gerador.setEstrategia(new ImpostoSaoPaulo());
                break;
            case "RJ":
                gerador.setEstrategia(new ImpostoRioJaneiro());
                break;
            case "CE":
                gerador.setEstrategia(new ImpostoCeara());
                break;
            case "MG":
                gerador.setEstrategia(new ImpostoMinasGerais());
                break;
            default:
                System.out.println("\n[Erro] Estado não cadastrado no sistema!");
                leitor.close();
                return; // Encerra o programa se o estado for inválido
        }

        // 4. Calcula e exibe o resultado final
        double impostoCalculado = gerador.processarVenda(valorVenda);
        System.out.println("\n====================================");
        System.out.println("Valor da Venda: R$ " + valorVenda);
        System.out.println("Imposto para " + estado + ": R$ " + impostoCalculado);
        System.out.println("Total com Imposto: R$ " + (valorVenda + impostoCalculado));
        System.out.println("====================================");

        leitor.close(); // Fecha o leitor para boa prática de memória
    }
}
