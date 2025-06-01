package br.com.NoctisTI.Invecta.repository.NoSQL;

import br.com.NoctisTI.Invecta.entity.NoSQL.EstablishmentNoSQLEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstablishmentNoSQLrepository extends MongoRepository<EstablishmentNoSQLEntity, String> {
}
