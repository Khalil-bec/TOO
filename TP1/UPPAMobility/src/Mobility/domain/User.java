package Mobility.domain;

public class User {
    // Question : attributs en private (et final) -> encapsulation.
    // Ils sont fixés à la création et ne peuvent pas être modifiés depuis
    // l'extérieur de la classe ; on y accède seulement en lecture via les getters.
    private final String id;
    private final String name;

    // constructeur
    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
