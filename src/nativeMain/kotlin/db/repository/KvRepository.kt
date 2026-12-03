package db.repository

import cinterop.NativeSqlite3
import model.db.Row

data class KvRow(
    override val id: Int,
    val value: String
): Row<Int>


class KvRepository(private val sql: NativeSqlite3) : Repository<KvRow, Int> {
    override fun all(): List<KvRow> = sql.execMany("SELECT key, value FROM kv").map { KvRow(it[0].toInt(), it[1]) }
    override fun delete(id: Int) {
        TODO("Not yet implemented")
    }

    fun select(key: Int) {
        sql
    }
}