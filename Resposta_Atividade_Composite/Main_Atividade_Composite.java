package Resposta_Atividade_Composite;

import java.util.ArrayList;
import java.util.List;

// ========== INTERFACE COMPONENT ==========
interface MenuComponent {
    void show();
}

// ========== LEAF (ITEM INDIVIDUAL) ==========
class MenuItem implements MenuComponent {
    private String name;
    
    public MenuItem(String name) {
        this.name = name;
    }
    
    @Override
    public void show() {
        System.out.println("-> " + name);  // Prefixo para itens simples
    }
}

// ========== COMPOSITE (MENU COM SUBITENS) ==========
class Menu implements MenuComponent {
    private String name;
    private List<MenuComponent> children;
    
    public Menu(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }
    
    public void add(MenuComponent item) {
        children.add(item);
    }
    
    public void remove(MenuComponent item) {
        children.remove(item);
    }
    
    @Override
    public void show() {
        System.out.println("+ " + name);  // Prefixo para menus principais
        for (MenuComponent child : children) {
            child.show();
        }
    }
}

// ========== CLASSE PRINCIPAL ==========
public class Main_Atividade_Composite {
    public static void main(String[] args) {
        // Criando a estrutura hierárquica do menu
        Menu arquivos = new Menu("ARQUIVOS");
        
        // Itens do menu ARQUIVOS
        MenuItem salvar = new MenuItem("SALVAR");
        MenuItem deletar = new MenuItem("DELETAR");
        Menu opcoes = new Menu("OPÇÕES");
        
        // Itens do submenu OPÇÕES
        MenuItem colar = new MenuItem("COLAR");
        MenuItem copiar = new MenuItem("COPIAR");
        
        // Montando a hierarquia
        opcoes.add(colar);
        opcoes.add(copiar);
        
        arquivos.add(salvar);
        arquivos.add(deletar);
        arquivos.add(opcoes);
        
        // Exibindo toda a estrutura
        System.out.println("=== ESTRUTURA DE MENUS ===");
        arquivos.show();
    }
}