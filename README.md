# UC12 - Aula 20: Java Swing (Primeira Interface Gráfica Desktop)

**Aluno:** Vitor Matheus Menezes de Araújo  
**Turma:** 14330  
**GitHub:** https://github.com/Vitor-matheus1  

## 1. Estrutura do Projeto

```text
Pacote_Aluno_Aula20/
├── README.md
└── src/
    └── techstore/
        ├── Main.java
        ├── model/
        │   └── Produto.java
        ├── dao/
        │   └── ProdutoDAO.java
        ├── util/
        │   └── FormatadorUtil.java
        ├── view/
        │   └── TechStoreView.java
        └── controller/
            └── TechStoreController.java
```

## 2. Componentes Swing e Layouts Utilizados

- **`JFrame`**: Janela principal (`TechStoreView`) com `EXIT_ON_CLOSE`, `pack()` e centralizada com `setLocationRelativeTo(null)`.
- **`JPanel`**: Painéis aninhados para cabeçalho, formulário central, área de ações e rodapé.
- **`JLabel`**: Rótulos descritivos e exibição de nome, preço, estoque e mensagens de status.
- **`JTextField` e `JButton`**: Campos de entrada para produto e quantidade, além dos botões **Consultar** e **Registrar Venda**.
- **Layout Managers**: `BorderLayout` (estrutura principal), `GridLayout` (formulário) e `FlowLayout` (cabeçalho e botões). Sem coordenadas absolutas.
- **EDT**: Inicialização segura via `SwingUtilities.invokeLater(...)` no `Main.java`.

## 3. Separação MVC

- **Model (`Produto`)**: Encapsula dados e validações de negócio (ex.: `vender(int quantidade)`).
- **View (`TechStoreView`)**: Apenas exibe e coleta informações da tela, sem regras comerciais.
- **Controller (`TechStoreController`)**: Trata cliques de botão, valida entrada numérica (`NumberFormatException`), chama `DAO`/`Model` e atualiza a `View`.
- **DAO (`ProdutoDAO`)**: Armazenamento em memória com produtos iniciais (`Mouse`, `Teclado`, `Monitor`).

## 4. Como Compilar e Executar

Na raiz da pasta `Pacote_Aluno_Aula20`:

```bash
javac -d bin src/techstore/model/*.java src/techstore/dao/*.java src/techstore/util/*.java src/techstore/view/*.java src/techstore/controller/*.java src/techstore/Main.java
java -cp bin techstore.Main
```
