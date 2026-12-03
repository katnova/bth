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
}
