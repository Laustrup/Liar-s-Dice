package sourcado.liars_dice.libraries

class PathLibrary {
  companion object {
    val DATABASE_SECRET_PATH = String.format(
      "%s%s",
      System.getProperty("user.dir"),
      "/src/main/resources/secrets/database_secrets.properties"
    )
    val APPLICATION_PROPERTIES_PATH = String.format(
      "%s%s",
      System.getProperty("user.dir"),
      "/src/main/resources/application.properties"
    )
  }
}