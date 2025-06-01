package br.com.NoctisTI.Invecta.entity.NoSQL;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import br.com.NoctisTI.Invecta.entity.GeoLocation;

@Document(collection = "establishments")
public class EstablishmentNoSQLEntity {
    
    @Id
    private String id;

    @Field("name")
    private String name;

    @Field("type")
    private String type;

    @Field("address")
    private String address;

    @Field("location")
    private GeoLocation location;

    // Construtores
    public EstablishmentNoSQLEntity() {}

    public EstablishmentNoSQLEntity(String id, String name, String type, String address, GeoLocation location) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.address = address;
        this.location = location;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public GeoLocation getLocation() { return location; }
    public void setLocation(GeoLocation location) { this.location = location; }
}
