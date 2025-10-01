package Resposta_Atividade_Strategy;

// 1. INTERFACE ESTRATÉGIA
interface EstrategiaCompressao {
    void comprimir(String nomeArquivo);
}

// 2. ESTRATÉGIAS CONCRETAS
class CompressaoRar implements EstrategiaCompressao {
    @Override
    public void comprimir(String nomeArquivo) {
        System.out.println("Comprimindo " + nomeArquivo + " em RAR...");
        // Lógica específica para compressão RAR (20 linhas de código)
    }
}

class CompressaoSeteZ implements EstrategiaCompressao {
    @Override
    public void comprimir(String nomeArquivo) {
        System.out.println("Comprimindo " + nomeArquivo + " em 7Z...");
        // Lógica específica para compressão 7Z (25 linhas de código)
    }
}

class CompressaoZip implements EstrategiaCompressao {
    @Override
    public void comprimir(String nomeArquivo) {
        System.out.println("Comprimindo " + nomeArquivo + " em ZIP...");
        // Lógica específica para compressão ZIP (15 linhas de código)
    }
}

// 3. CONTEXTO (COMPACTADOR)
class Compactador {
    private EstrategiaCompressao estrategia;
    
    public void definirEstrategia(EstrategiaCompressao estrategia) {
        this.estrategia = estrategia;  // Configura a estratégia
    }
    
    public void comprimirArquivo(String nomeArquivo) {
        if (estrategia == null) {
            System.out.println("Erro: Nenhuma estratégia de compressão definida!");
            return;
        }
        estrategia.comprimir(nomeArquivo); // DELEGAÇÃO para a estratégia
    }
}

// 4. DEMONSTRAÇÃO DE EXTENSIBILIDADE (NOVO FORMATO)
class CompressaoTar implements EstrategiaCompressao {
    @Override
    public void comprimir(String nomeArquivo) {
        System.out.println("Comprimindo " + nomeArquivo + " em TAR...");
        // Nova lógica de compressão TAR
    }
}

// 5. CLASSE PRINCIPAL
public class Main_Atividade_Strategy {
    public static void main(String[] args) {
        Compactador compactador = new Compactador();
        
        System.out.println("=== SISTEMA DE COMPRESSÃO COM STRATEGY ===");
        
        // Comprimindo com ZIP
        compactador.definirEstrategia(new CompressaoZip());
        compactador.comprimirArquivo("documento.pdf");
        
        // Comprimindo com RAR
        compactador.definirEstrategia(new CompressaoRar());
        compactador.comprimirArquivo("imagem.png");
        
        // Comprimindo com 7Z
        compactador.definirEstrategia(new CompressaoSeteZ());
        compactador.comprimirArquivo("video.mp4");
        
        // Demonstração: Adicionando novo formato sem modificar o Compactador
        System.out.println("\n=== ADICIONANDO NOVO FORMATO TAR ===");
        compactador.definirEstrategia(new CompressaoTar());
        compactador.comprimirArquivo("backup.sql");
        
        System.out.println("\n=== VANTAGENS DO STRATEGY ===");
        System.out.println("- Elimina condicionais complexas");
        System.out.println("- Fácil adição de novos formatos");
        System.out.println("- Cada algoritmo isolado em sua classe");
        System.out.println("- Facilita testes e manutenção");
    }
}
