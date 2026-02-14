package kz.z1z.asdsadsad;

import jakarta.transaction.Transactional;
import kz.z1z.asdsadsad.conf.IntegrationTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

public class CountryTest extends IntegrationTest {

    @Autowired
    private CustomService service;

    @Autowired
    private CountryRepo countryRepo;

    @Autowired
    private CityRepo cityRepo;

    @Override
    @AfterEach
    protected void tearDown() {
        super.tearDown();
        assertThat(countryRepo.findAll()).isEmpty();
        assertThat(cityRepo.findAll()).isEmpty();
    }

    @Test
    void testWithJpa() {
        transactionOperations.executeWithoutResult(_ -> service.saveByJpaRepo());
    }

    @Test
    void testWithJdbc() {
        transactionOperations.executeWithoutResult(_ -> service.saveByJdbc());
    }

//    @Test
//    @Transactional
//    void testThereIsNoCountryLeftInDb() {
//        assertThat(countryRepo.findAll()).isEmpty();
//    }

}
