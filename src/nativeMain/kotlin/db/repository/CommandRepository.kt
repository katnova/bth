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

    override fun select(id: Int): CommandRow {
        return with(sql.execOne("SELECT id, command FROM commands WHERE id = $id;")) {
            CommandRow(
                id = this[0].toInt(),
                command = this[1]
            )
        }
    }

    override fun insert(row: CommandRow): Int {
        return sql.execReturningId("INSERT INTO commands (command) VALUES ('${row.command}') RETURNING id;")
    }
}