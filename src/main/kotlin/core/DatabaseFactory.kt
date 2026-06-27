package core

import org.h2.engine.Database
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction
import java.io.File

object DatabaseFactory {

    fun init() {
        // 1. Resolve the Windows AppData directory securely
        val appDataDir = System.getenv("LOCALAPPDATA") ?: System.getProperty("user.home")
        val dbFolder = File("$appDataDir/PersonalChessTrainer/data")

        // 2. Ensure the directory structure exists before H2 tries to create the file
        if (!dbFolder.exists()) {
            dbFolder.mkdirs()
        }

        // 3. Define the H2 database path. (H2 will automatically append .mv.db to this filename)
        val dbPath = "${dbFolder.absolutePath}/chess_reps_db"
        val jdbcUrl = "jdbc:h2:file:$dbPath;DB_CLOSE_DELAY=-1;AUTO_SERVER=TRUE"
        val driverClassName = "org.h2.Driver"

        // 4. Initialize the database connection
        Database.connect(jdbcUrl, driverClassName)

        // 5. Initialize the tables
        // Note: Uncomment this block once you create your Openings and Lines objects in the data package
        /*
        transaction {
            SchemaUtils.create(Openings, Lines)
        }
        */
    }
}