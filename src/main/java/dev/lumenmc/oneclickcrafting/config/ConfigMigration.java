package dev.lumenmc.oneclickcrafting.config;

import com.google.gson.Gson;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/** One-time copy of the pre-rename config (oneclickcrafting.json) to lumenoneclickcrafting.json. */
public final class ConfigMigration {
   public static final String OLD_NAME = "oneclickcrafting.json";
   public static final String NEW_NAME = "lumenoneclickcrafting.json";

   private ConfigMigration() {
   }

   /**
    * @return the parsed file, or null when it cannot be read; it is then left as it is, with a copy in
    * {@code <name>.broken} so a later save from the settings screen cannot lose it.
    */
   public static <T> T readOrKeepBroken(Path file, Gson gson, Class<T> type) {
      try {
         T value = gson.fromJson(Files.readString(file), type);
         if (value != null) return value;
      } catch (IOException | RuntimeException e) {
         System.err.println("[Lumen One Click Crafting] Could not read " + file.getFileName() + ": " + e);
      }
      try {
         Files.copy(file, file.resolveSibling(file.getFileName() + ".broken"), StandardCopyOption.REPLACE_EXISTING);
      } catch (IOException e) {
         System.err.println("[Lumen One Click Crafting] Could not keep a copy: " + e);
      }
      return null;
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
