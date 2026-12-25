package sourcado.liars_dice.libraries

import sourcado.liars_dice.libraries.PathLibrary.Companion.APPLICATION_PROPERTIES_PATH
import sourcado.liars_dice.libraries.PathLibrary.Companion.DATABASE_SECRET_PATH
import java.io.FileInputStream
import java.util.*

class PropertiesLibrary {
  companion object {
    const val DRIVER_PROPERTY_NAME = "sourcado.datasource.driver"
    const val DATABASE_URL_PROPERTY_NAME = "sourcado.datasource.url"
    const val DATABASE_USERNAME_PROPERTY_NAME = "sourcado.datasource.username"
    const val DATABASE_PASSWORD_PROPERTY_NAME = "sourcado.datasource.password"

    fun getProperties(): Properties {
      val secrets = getSecrets()
      val properties = getApplicationProperties()

      properties.putAll(secrets)
      return properties
    }

    private fun getSecrets(): Properties {
      return loadProperties(DATABASE_SECRET_PATH)
    }

    private fun getApplicationProperties(): Properties {
      return loadProperties(APPLICATION_PROPERTIES_PATH)
    }

    private fun loadProperties(path: String): Properties {
      return Properties().apply {
        FileInputStream(path).use {
          load(it)
        }
      }
    }
  }
}