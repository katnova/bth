package db.repository

import cinterop.NativeSqlite3
import model.db.DirectoryRow

class DirectoryRepository(private val sql: NativeSqlite3) : Repository<DirectoryRow, Int> {
    override fun all(): List<DirectoryRow> {
        return sql.execMany("SELECT id, path FROM directories;").map {
            DirectoryRow(id = it[0].toInt(), path = it[1])
        }
    }

    override fun delete(id: Int) {
        sql.rawExec("DELETE FROM directories WHERE id = $id;")
    }

    override fun select(id: Int): DirectoryRow {
        return with(sql.execOne("SELECT id, path FROM directories WHERE id = $id;")) {
            DirectoryRow(this[0].toInt(), this[1])
        }
    }

    override fun insert(row: DirectoryRow): Int {
        return sql.execReturningId("INSERT INTO directories (path) VALUES ('${row.path}') RETURNING id;")
    }
}
