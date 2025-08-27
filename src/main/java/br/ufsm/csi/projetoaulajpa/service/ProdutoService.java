package br.ufsm.csi.projetoaulajpa.service;

import br.ufsm.csi.projetoaulajpa.model.Produto;
import br.ufsm.csi.projetoaulajpa.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProdutoService {
    private final Map<Long, Produto> db = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto criar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id).orElse(null);
    }

    public Produto atualizar(Long id, Produto dados) {
        Optional<Produto> optionalProduto = produtoRepository.findById(id);
        if (optionalProduto.isPresent()) {
            Produto produto = optionalProduto.get();
            produto.setNome(dados.getNome());
            produto.setPreco(dados.getPreco());
            produto.setEstoque(dados.getEstoque());
            return produtoRepository.save(produto);
        }
        return null;
    }

    public void deletar(Long id) {
        produtoRepository.deleteById(id);
    }

    private void seedMock() {
        criar(new Produto(null, "Teclado Mecânico", 299.90, 15));
        criar(new Produto(null, "Mouse Gamer", 159.50, 34));
        criar(new Produto(null, "Monitor 24\" FHD", 899.00, 8));
        criar(new Produto(null, "Headset USB", 199.00, 22));
    }
}
