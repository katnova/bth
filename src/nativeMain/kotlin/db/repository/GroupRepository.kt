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

    override fun select(id: Int): GroupRow {
        return with(sql.execOne("SELECT id, name FROM groups WHERE id = $id;")) {
            GroupRow(this[0].toInt(), this[1])
        }
    }

    override fun insert(row: GroupRow): Int {
        return sql.execReturningId("INSERT INTO groups (name) VALUES ('${row.name}');")
    }
}