package sourcado.liars_dice.configs

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import sourcado.liars_dice.libraries.PathLibrary.Companion.DATABASE_SECRET_PATH
import java.io.FileInputStream
import java.util.Properties
import javax.sql.DataSource

@Configuration
@ConfigurationProperties(prefix = "spring.datasource")
class DatabaseConfiguration : HikariConfig() {
    private fun setup() {
        val secrets = Properties().apply {
            FileInputStream(DATABASE_SECRET_PATH).use { load(it) }
        }

        setDriverClassName(secrets.getProperty("spring.datasource.driver"))
        setJdbcUrl(secrets.getProperty("spring.datasource.url"))
        username = secrets.getProperty("spring.datasource.username")
        password = secrets.getProperty("spring.datasource.password")
    }

    @Bean
    fun dataSource(): DataSource {
        setup()
        return HikariDataSource(this)
    }
}