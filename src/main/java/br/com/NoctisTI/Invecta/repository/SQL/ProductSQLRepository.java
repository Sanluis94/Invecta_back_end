package br.com.NoctisTI.Invecta.repository.SQL;

import br.com.NoctisTI.Invecta.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductSQLRepository extends JpaRepository<Product, Long> {
}