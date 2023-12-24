package cz.cvut.ear.privatelib.model;

public enum Role {
    LIBRARIAN("ROLE_LIBRARIAN"), USER("ROLE_USER");

    private final String name;

    Role(String name) { this.name = name; }

    //необязательный метод, посмотрим, нужен ли
    @Override
    public String toString() {return  name;}
}
