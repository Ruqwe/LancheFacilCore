package br.com.lanchefacil;

import br.com.lanchefacil.model.*;
import br.com.lanchefacil.repository.*;
import br.com.lanchefacil.service.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Repository<Categoria> categorias = new MemoriaRepository<>();
        Categoria lanches = categorias.salvar(new Categoria(0, "Lanches"));
        ProdutoService produtos = new ProdutoService(new MemoriaRepository<>(), categorias);

        Produto p = produtos.cadastrar("X-Burger", new BigDecimal("15.00"), lanches.id());
        verificar("cadastro de produto", produtos.listar().size() == 1);
        p = produtos.atualizar(p.id(), "X-Salada", new BigDecimal("17.00"), lanches.id());
        verificar("edição de produto", produtos.listar().get(0).nome().equals("X-Salada"));
        Pedido pedido = new Pedido(List.of(new ItemPedido(p, 2)));
        verificar("total do pedido", pedido.total().compareTo(new BigDecimal("34.00")) == 0);
        produtos.excluir(p.id());
        verificar("exclusão de produto", produtos.listar().isEmpty());

        ClienteService clientes = new ClienteService(new MemoriaRepository<>());
        clientes.cadastrar("Ana Costa", "9999-1111");
        verificar("cadastro de cliente", clientes.listar().size() == 1);

        AutenticacaoService login = new AutenticacaoService((u, s) -> Optional.empty());
        verificar("login vazio recusado", login.autenticar("", "").isEmpty());
    }

    private static void verificar(String nome, boolean ok) {
        if (!ok) throw new AssertionError("FALHOU: " + nome);
        System.out.println("OK: " + nome);
    }
}
