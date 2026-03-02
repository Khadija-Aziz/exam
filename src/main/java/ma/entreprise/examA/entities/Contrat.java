package ma.entreprise.examA.entities;
import javax.persistence.*;

import java.util.Date;

@Entity
@NamedQueries({
        @NamedQuery(name = "findByClient", query = "from Contrat C where C.client = :client"),
        @NamedQuery(name = "findByDateFin", query = "from Contrat C where C.dateFin > :dateFin"),
        @NamedQuery(name = "findByAssurance", query = "from Contrat C where C.assurance = :assurance")
})

public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String statut;

    @Temporal(TemporalType.DATE)
    private Date dateDebut;
private Date dateFin;

    @ManyToOne

    private Client client;

    @ManyToOne

    private Assurance assurance;


    public Contrat() {
    }

    public Contrat(Date dateDebut, Date dateFin, String statut) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = statut;
        this.client = client;
        this.assurance = assurance;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date  getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date  getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Assurance getAssurance() {
        return assurance;
    }

    public void setAssurance(Assurance assurance) {
        this.assurance = assurance;
    }

    @Override
    public String toString() {
        return "Contrat{" +
                "id=" + id +
                ", dateDebut='" + dateDebut + '\'' +
                ", dateFin='" + dateFin + '\'' +
                ", statut='" + statut + '\'' +
                '}';
    }
}
