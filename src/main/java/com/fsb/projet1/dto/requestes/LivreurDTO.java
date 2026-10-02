package com.fsb.projet1.dto.requestes;

public class LivreurDTO {

    private Long id;
    private String name;
    private String email;
    private Long commandesA;

    public LivreurDTO(Long id, String name, String email, long commandesA) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.commandesA = commandesA;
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

    public long getCommandesA() {
        return commandesA;
    }

    public void setCommandesA(long commandesA) {
        this.commandesA = commandesA;
    }
}