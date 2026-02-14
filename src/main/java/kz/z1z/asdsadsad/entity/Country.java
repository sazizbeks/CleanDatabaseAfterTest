package kz.z1z.asdsadsad.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Country extends AbstractEntity {

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "country", fetch = FetchType.LAZY)
    private List<City> cities = new ArrayList<>();

    public List<City> getCities() {
        return cities;
    }
}
