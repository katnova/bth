package db.repository

import cinterop.NativeSqlite3
import model.db.Row

data class GroupRow(
    override val id: Int,
    val name: String
): Row<Int>

class GroupRepository(private val sql: NativeSqlite3): Repository<GroupRow, Int> {
    override fun all(): List<GroupRow> {
        return sql.execMany("SELECT id, name FROM groups").map {
            GroupRow(it[0].toInt(), it[1])
        }
    }

    override fun delete(id: Int) {
        sql.rawExec("DELETE FROM groups WHERE id = $id;")
    }


}