package db.repository

import cinterop.NativeSqlite3
import model.db.CommandRow

class CommandRepository(private val sql: NativeSqlite3) : Repository<CommandRow, Int> {
    override fun all(): List<CommandRow> {
        return sql.execMany("SELECT id, command FROM commands;").map {
            CommandRow(id = it[0].toInt(), command = it[1])
        }
    }

    override fun delete(id: Int) {
        sql.rawExec("DELETE FROM commands WHERE id = $id;")
    }
}