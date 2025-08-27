package br.ufsm.csi.projetoaulajpa.service;

import br.ufsm.csi.projetoaulajpa.model.Produto;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProdutoService {
    private final Map<Long, Produto> db = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public ProdutoService() {
        seedMock();
    }

    public Produto criar(Produto produto) {
        Long id = sequence.incrementAndGet();
        produto.setId(id);
        db.put(id, produto);
        return produto;
    }

    public List<Produto> listarTodos() {
        return new ArrayList<>(db.values());
    }

    public Produto buscarPorId(Long id) {
        return db.get(id);
    }

    public Produto atualizar(Long id, Produto dados) {
        Produto existente = db.get(id);
        if (existente == null) return null;

        if (dados.getNome() != null) existente.setNome(dados.getNome());
        if (dados.getPreco() != null) existente.setPreco(dados.getPreco());
        if (dados.getEstoque() != null) existente.setEstoque(dados.getEstoque());
        return existente;
    }

    public void deletar(Long id) {
        db.remove(id);
    }

    private void seedMock() {
        criar(new Produto(null, "Teclado Mecânico", 299.90, 15));
        criar(new Produto(null, "Mouse Gamer", 159.50, 34));
        criar(new Produto(null, "Monitor 24\" FHD", 899.00, 8));
        criar(new Produto(null, "Headset USB", 199.00, 22));
    }
}
