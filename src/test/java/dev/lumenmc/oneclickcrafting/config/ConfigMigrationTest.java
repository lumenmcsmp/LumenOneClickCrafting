package dev.lumenmc.oneclickcrafting.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ConfigMigrationTest {
   @Test
   void copiesOldConfigOnceAndKeepsOld(@TempDir Path dir) throws Exception {
      Files.writeString(dir.resolve(ConfigMigration.OLD_NAME), "{\"hold_repeat\":false}");
      assertTrue(ConfigMigration.migrate(dir));
      assertEquals("{\"hold_repeat\":false}", Files.readString(dir.resolve(ConfigMigration.NEW_NAME)));
      assertTrue(Files.exists(dir.resolve(ConfigMigration.OLD_NAME)));
      assertFalse(ConfigMigration.migrate(dir));
   }

   @Test
   void doesNotOverwriteExistingNewConfig(@TempDir Path dir) throws Exception {
      Files.writeString(dir.resolve(ConfigMigration.OLD_NAME), "old");
      Files.writeString(dir.resolve(ConfigMigration.NEW_NAME), "new");
      assertFalse(ConfigMigration.migrate(dir));
      assertEquals("new", Files.readString(dir.resolve(ConfigMigration.NEW_NAME)));
   }

   @Test
   void nothingToMigrate(@TempDir Path dir) throws Exception {
      assertFalse(ConfigMigration.migrate(dir));
      assertFalse(Files.exists(dir.resolve(ConfigMigration.NEW_NAME)));
   }
}
