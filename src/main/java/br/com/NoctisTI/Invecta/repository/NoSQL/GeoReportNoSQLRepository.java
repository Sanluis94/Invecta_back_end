package br.com.NoctisTI.Invecta.repository.NoSQL;

import br.com.NoctisTI.Invecta.entity.NoSQL.GeoReportNoSQLEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeoReportNoSQLRepository extends MongoRepository<GeoReportNoSQLEntity, String> {
}
