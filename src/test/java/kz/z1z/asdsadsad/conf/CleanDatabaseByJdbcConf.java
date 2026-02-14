package kz.z1z.asdsadsad.conf;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class CleanDatabaseByJdbcConf {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final Set<String> TABLES_TO_PRESERVE = Set.of(
            "flyway_schema_history",
            "city"
    );

    public void cleanDatabase() {
        List<String> tablesToTruncate = jdbcTemplate.query(
                        """
                        SELECT table_name 
                        FROM information_schema.tables 
                        WHERE table_schema = 'public' 
                        AND table_type = 'BASE TABLE'
                        """,
                        (rs, rowNum) -> rs.getString("table_name")
                ).stream()
                .filter(table -> !TABLES_TO_PRESERVE.contains(table))
                .toList();

        if (!tablesToTruncate.isEmpty()) {
            String truncateSQL = "TRUNCATE TABLE " +
                    String.join(", ", tablesToTruncate) +
                    " CASCADE";
            jdbcTemplate.execute(truncateSQL);
        }
    }

}
