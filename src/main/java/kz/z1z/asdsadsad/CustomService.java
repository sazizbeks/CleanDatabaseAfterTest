package kz.z1z.asdsadsad;

import jakarta.transaction.Transactional;
import kz.z1z.asdsadsad.entity.City;
import kz.z1z.asdsadsad.entity.Country;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Service;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Service
public class CustomService {

    @Autowired
    private CountryRepo countryRepo;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Transactional
    public void saveByJpaRepo() {
        Country country = new Country();
        City city = new City();
        country.getCities().add(city);
        countryRepo.save(country);

        System.out.println(country);
    }

    @Transactional
    public void saveByJdbc() {
        jdbcTemplate.update("INSERT INTO country DEFAULT VALUES");
        List<Country> all = countryRepo.findAll();
        System.out.println(all);
        jdbcTemplate.update("INSERT INTO city (country_id) VALUES (?)", new PreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps) throws SQLException {
                ps.setLong(1, all.getFirst().getId());
            }
        });
    }

}
