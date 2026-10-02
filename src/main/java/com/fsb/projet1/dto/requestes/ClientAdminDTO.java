package com.fsb.projet1.dto.requestes;
//ce sont des donnees njibouha ml database  w nb3thouha lel angular
public class ClientAdminDTO {
    private Long id;
    private String name;
    private String email;
    private Long nbCommandes;

    public ClientAdminDTO(Long id, String name, String email, long nbCommandes) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.nbCommandes = nbCommandes;
    }

    public ClientAdminDTO(String name, String email, long nbCommandes) {
        this.name = name;
        this.email = email;
        this.nbCommandes = nbCommandes;
    }

    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public long getNbCommandes() {
        return nbCommandes;
    }


    public void setNbCommandes(long nbCommandes) {
        this.nbCommandes = nbCommandes;
    }
}
