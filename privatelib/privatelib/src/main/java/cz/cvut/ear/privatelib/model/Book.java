package cz.cvut.ear.privatelib.model;

import jakarta.persistence.*;

import java.util.List;


@Entity
public class Book extends Title {

    private Boolean reserved = false;

    private Boolean physicallytaken = false;
    private Boolean loaned = false;


    public Boolean getReserved() {
        return reserved;
    }

    public void setReserved(Boolean reserved) {
        this.reserved = reserved;
    }

    public Boolean getPhysicallytaken() {
        return physicallytaken;
    }

    public void setPhysicallytaken(Boolean physicallytaken) {
        this.physicallytaken = physicallytaken;
    }

    public Boolean getLoaned() {
        return loaned;
    }

    public void setLoaned(Boolean loaned) {
        this.loaned = loaned;
    }


}
