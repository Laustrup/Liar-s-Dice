package sourcado.liars_dice.libraries

import lombok.Getter

@Getter
class PathLibrary {
    companion object {
        val DATABASE_SECRET_PATH = String.format("%s%s",
            System.getProperty("user.dir"),
            "/src/main/resources/secrets/database_secrets.properties"
        );
    }
}