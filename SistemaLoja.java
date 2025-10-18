import java.time.LocalDate;
import java.util.*;

// Classe abstrata Pessoa
abstract class Pessoa {
    protected int id;
    protected String nome;

    public Pessoa(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    public abstract String getIdentificacao();
}

// Classe Cliente
class Cliente extends Pessoa {
    private List<Pedido> pedidos = new ArrayList<>();

    public Cliente(int id, String nome) {
        super(id, nome);
    }

    public void addPedido(Pedido p) { pedidos.add(p); }
    public List<Pedido> getPedidos() { return pedidos; }

    @Override
    public String getIdentificacao() { return "CLI-" + id; }
}

// Classe Funcionario
class Funcionario extends Pessoa {
    private String cargo;
    private List<Pedido> pedidos = new ArrayList<>();

    public Funcionario(int id, String nome, String cargo) {
        super(id, nome);
        this.cargo = cargo;
    }

    @Override
    public String getIdentificacao() { return "FUNC-" + id; }
    public String getCargo() { return cargo; }

    public Pedido registrarPedido(int idPedido, Cliente cliente) {
        return new Pedido(idPedido, cliente, this);
    }

    public void addPedido(Pedido p) { pedidos.add(p); }
    public List<Pedido> getPedidos() { return pedidos; }

    public Produto cadastrarProduto(int id, String nome, double preco) {
        return new Produto(id, nome, preco);
    }
}

// Classe Produto
class Produto {
    private int id;
    private String nome;
    private double preco;

    public Produto(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
}

// Classe ItemPedido
class ItemPedido {
    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
}

// Classe Pedido
class Pedido {
    private int id;
    private LocalDate data;
    private Cliente cliente;
    private Funcionario funcionario;
    private List<ItemPedido> itens = new ArrayList<>();

    public Pedido(int id, Cliente cliente, Funcionario funcionario) {
        this.id = id;
        this.data = LocalDate.now();
        this.cliente = cliente;
        this.funcionario = funcionario;
        cliente.addPedido(this);
        funcionario.addPedido(this);
    }

    public void addItem(Produto produto, int qtd) {
        itens.add(new ItemPedido(produto, qtd));
    }

    public double total() {
        return itens.stream()
            .mapToDouble(i -> i.getProduto().getPreco() * i.getQuantidade())
            .sum();
    }

    public int getId() { return id; }
    public LocalDate getData() { return data; }
    public Cliente getCliente() { return cliente; }
    public Funcionario getFuncionario() { return funcionario; }
    public List<ItemPedido> getItens() { return itens; }
}

public class SistemaLoja {
    public static void main(String[] args) {
        // Criando um cliente e um funcionário
        Cliente cliente = new Cliente(1, "Maria Silva");
        Funcionario funcionario = new Funcionario(100, "João Souza", "Vendedor");

        // Funcionário cadastra produtos
        Produto p1 = funcionario.cadastrarProduto(10, "Notebook", 3500.00);
        Produto p2 = funcionario.cadastrarProduto(11, "Mouse", 80.00); 
        Produto p3 = funcionario.cadastrarProduto(12, "Teclado", 150.00);

        // Funcionário registra um pedido para o cliente
        Pedido pedido = funcionario.registrarPedido(5001, cliente);

        // Adicionando itens ao pedido
        pedido.addItem(p1, 1);
        pedido.addItem(p2, 2);
        pedido.addItem(p3, 1);

        // Exibindo informações
        System.out.println("Pedido ID: " + pedido.getId());
        System.out.println("Data: " + pedido.getData());
        System.out.println("Cliente: " + pedido.getCliente().getNome());
        System.out.println("Registrado por: " + pedido.getFuncionario().getNome() + " (" + funcionario.getCargo() + ")");
        System.out.println("Itens do pedido:");
        for (ItemPedido item : pedido.getItens()) {
            System.out.println("- " + item.getProduto().getNome() + " x" + item.getQuantidade() +
                               " = R$ " + (item.getProduto().getPreco() * item.getQuantidade()));
        }
        System.out.println("Total do pedido: R$ " + pedido.total());
    }
}
