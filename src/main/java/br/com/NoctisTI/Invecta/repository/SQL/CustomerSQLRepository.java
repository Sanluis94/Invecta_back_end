package br.com.NoctisTI.Invecta.repository.SQL;

import br.com.NoctisTI.Invecta.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerSQLRepository extends JpaRepository<Customer, Long> {
}
