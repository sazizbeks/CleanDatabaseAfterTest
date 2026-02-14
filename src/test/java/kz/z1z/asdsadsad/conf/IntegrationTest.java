package kz.z1z.asdsadsad.conf;

import kz.z1z.asdsadsad.CityRepo;
import kz.z1z.asdsadsad.CountryRepo;
import org.junit.jupiter.api.AfterEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jpa.test.autoconfigure.AutoConfigureTestEntityManager;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureWebMvc;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.support.TransactionOperations;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

@SpringBootTest
@Testcontainers
@AutoConfigureWebMvc
@AutoConfigureTestEntityManager
abstract public class IntegrationTest {

    @Autowired
    private CleanDatabaseByJdbcConf cleanDatabaseByJdbcConf;

    @Autowired
    private CountryRepo countryRepo;

    @Autowired
    private CityRepo cityRepo;

    @Autowired
    protected TestEntityManager entityManager;

    @Autowired
    protected TransactionOperations transactionOperations;

    @Container
    static PostgreSQLContainer postgresContainer = new PostgreSQLContainer(DockerImageName.parse("postgres:latest"))
            .withReuse(true);

    @DynamicPropertySource
    static void setProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgresContainer::getJdbcUrl);
        registry.add("spring.datasource.username", postgresContainer::getUsername);
        registry.add("spring.datasource.password", postgresContainer::getPassword);
    }

    static {
        postgresContainer.start();
    }

    @AfterEach
    protected void tearDown() {
        System.out.println("After each123");

        System.out.println(countryRepo.findAll());
        System.out.println(cityRepo.findAll());

        cleanDatabaseByJdbcConf.cleanDatabase();

        System.out.println(countryRepo.findAll());
        System.out.println(cityRepo.findAll());

        System.out.println("After each finished...");
        System.out.println("Test ended");
    }
}
