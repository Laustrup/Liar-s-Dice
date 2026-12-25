package sourcado.liars_dice.configs

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import sourcado.liars_dice.libraries.PropertiesLibrary.Companion.DATABASE_PASSWORD_PROPERTY_NAME
import sourcado.liars_dice.libraries.PropertiesLibrary.Companion.DATABASE_URL_PROPERTY_NAME
import sourcado.liars_dice.libraries.PropertiesLibrary.Companion.DATABASE_USERNAME_PROPERTY_NAME
import sourcado.liars_dice.libraries.PropertiesLibrary.Companion.DRIVER_PROPERTY_NAME
import sourcado.liars_dice.libraries.PropertiesLibrary.Companion.getProperties

import javax.sql.DataSource

@Configuration
@ConfigurationProperties(prefix = "spring.datasource")
class DatabaseConfiguration : HikariConfig() {

    @Bean
    fun dataSource(): DataSource {
        setup()
        return HikariDataSource(this)
    }

    private fun setup() {
        val properties = getProperties()

        setDriverClassName(properties.getProperty(DRIVER_PROPERTY_NAME))
        setJdbcUrl(properties.getProperty(DATABASE_URL_PROPERTY_NAME))
        username = properties.getProperty(DATABASE_USERNAME_PROPERTY_NAME)
        password = properties.getProperty(DATABASE_PASSWORD_PROPERTY_NAME)
    }
}