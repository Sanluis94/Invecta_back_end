package br.com.NoctisTI.Invecta.entity.NoSQL;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "geo_reports")
public class GeoReportNoSQLEntity {

    @Id
    private String id;

    @Field("establishment_id")
    private String establishmentId;

    @Field("report_date")
    private String reportDate;

    @Field("details")
    private String details;

    // Construtores
    public GeoReportNoSQLEntity() {}

    public GeoReportNoSQLEntity(String id, String establishmentId, String reportDate, String details) {
        this.id = id;
        this.establishmentId = establishmentId;
        this.reportDate = reportDate;
        this.details = details;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEstablishmentId() { return establishmentId; }
    public void setEstablishmentId(String establishmentId) { this.establishmentId = establishmentId; }

    public String getReportDate() { return reportDate; }
    public void setReportDate(String reportDate) { this.reportDate = reportDate; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
