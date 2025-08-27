package br.ufsm.csi.projetoaulajpa.repository;

import br.ufsm.csi.projetoaulajpa.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
