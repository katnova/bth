package db.repository

import cinterop.NativeSqlite3
import model.db.BookmarkRow

class BookmarkRepository(private val sql: NativeSqlite3): Repository<BookmarkRow, Int> {
    override fun all(): List<BookmarkRow> {
        return sql.execMany("SELECT id, cmd_id, \"group\" FROM bookmarks;").map {
            BookmarkRow(it[0].toInt(), it[1].toInt(), it[2].toIntOrNull())
        }
    }

    override fun delete(id: Int) {
        sql.rawExec("DELETE FROM bookmarks WHERE id = $id;")
    }

    override fun select(id: Int): BookmarkRow {
        return with(sql.execOne("SELECT id, cmd_id, \"group\" FROM bookmarks WHERE id = $id;")) {
            BookmarkRow(this[0].toInt(), this[1].toInt(), this[2].toIntOrNull())
        }
    }

    override fun insert(row: BookmarkRow): Int {
        val groupVal = row.groupId?.toString() ?: "NULL"
        return sql.execReturningId("INSERT INTO bookmarks (cmd_id, \"group\") VALUES (${row.cmdId}, $groupVal) RETURNING id;")
    }
}