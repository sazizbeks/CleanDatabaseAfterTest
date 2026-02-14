package kz.z1z.asdsadsad.entity;

import jakarta.persistence.*;

@Entity
public class City extends AbstractEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    private Country country;

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }
}
