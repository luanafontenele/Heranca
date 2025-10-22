package br.edu.fatecpg.herança.model;

public interface Autenticavel {
    boolean login(String usuario, String senha);
    void logout();
}