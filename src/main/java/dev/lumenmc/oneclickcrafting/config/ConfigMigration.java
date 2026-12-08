package dev.lumenmc.oneclickcrafting.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** One-time copy of the pre-rename config (oneclickcrafting.json) to lumenoneclickcrafting.json. */
public final class ConfigMigration {
   public static final String OLD_NAME = "oneclickcrafting.json";
   public static final String NEW_NAME = "lumenoneclickcrafting.json";

   private ConfigMigration() {
   }

   /** Copies the old file to the new name if the old exists and the new does not. Never deletes the old one. */
   public static boolean migrate(Path configDir) throws IOException {
      Path oldFile = configDir.resolve(OLD_NAME);
      Path newFile = configDir.resolve(NEW_NAME);
      if (Files.exists(oldFile) && !Files.exists(newFile)) {
         Files.copy(oldFile, newFile);
         return true;
      }
      return false;
   }
}
