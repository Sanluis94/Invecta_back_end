package br.com.NoctisTI.Invecta.repository.SQL;

import br.com.NoctisTI.Invecta.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierSQLRepository extends JpaRepository<Supplier, Long> {
}
