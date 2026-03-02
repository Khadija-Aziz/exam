package ma.entreprise.examA.entities;

import javax.persistence.*;

import java.util.Date;
import java.util.List;
@Entity
@Table(name = "assurence")
@NamedQueries({
        @NamedQuery(
                name = "findByType",
                query = "FROM A a WHERE a.cin = :cin"
        )
})
public class Assurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String type;
    private Double montant;
    private String couverture;


    @OneToMany(mappedBy = "assurance", fetch = FetchType.EAGER)
    private List<Contrat> contrats;






    public Assurance() {
    }

    public Assurance(String type,double montant, String couverture) {
        this.type = type;
        this.montant = montant;
        this.couverture = couverture;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double  getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public String getCouverture() {
        return couverture;
    }

    public void setCouverture(String couverture) {
        this.couverture = couverture;
    }


    public List<Contrat> getContrats() {
        return contrats;
    }

    public void setContrats(List<Contrat> contrats) {
        this.contrats = contrats;
    }
    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", montant='" + montant + '\'' +
                ", couverture='" + couverture + '\'' +
                '}';
    }
}
