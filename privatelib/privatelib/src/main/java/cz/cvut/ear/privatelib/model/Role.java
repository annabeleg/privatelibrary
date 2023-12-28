package cz.cvut.ear.privatelib.model;

public enum Role {
    LIBRARIAN("ROLE_LIBRARIAN"), USER("ROLE_USER"), GUEST("ROLE_GUEST");

    private final String name;

    Role(String name) { this.name = name; }

    @Override
    public String toString() {return  name;}
}
