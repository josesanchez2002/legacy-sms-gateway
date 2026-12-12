package dev.josesanchez.smsgateway;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Boots the whole app against the in-memory H2 database and checks Flyway applied V1.
 */
@SpringBootTest
class FlywayMigrationTest {

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void contextLoadsAndSmsMessageTableExists() {
        Integer count = jdbc.queryForObject(
                "SELECT count(*) FROM information_schema.tables WHERE lower(table_name) = 'sms_message'",
                Integer.class);
        assertThat(count).isEqualTo(1);
    }

    @Test
    void flywayRecordedVersion1() {
        String version = jdbc.queryForObject(
                "SELECT \"version\" FROM \"flyway_schema_history\" WHERE \"success\" ORDER BY \"installed_rank\" DESC LIMIT 1",
                String.class);
        assertThat(version).isEqualTo("1");
    }
}
