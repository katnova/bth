package db.repository

import cinterop.NativeSqlite3
import kotlin.time.Clock.System.now
import model.db.SessionRow
import util.parseEpochRealtime

class SessionRepository(private val sql: NativeSqlite3) : Repository<SessionRow, Int> {
    override fun all(): List<SessionRow> {
        return sql.execMany("SELECT id, start_epoch FROM sessions;").map {
            SessionRow(id = it[0].toInt(), startEpoch = parseEpochRealtime(it[1]))
        }
    }

    override fun delete(id: Int) {
        sql.rawExec("DELETE FROM sessions WHERE id = $id;")
    }

    override fun select(id: Int): SessionRow {
        return with(sql.execOne("SELECT id, start_epoch FROM sessions WHERE id = $id;")) {
            SessionRow(this[0].toInt(), parseEpochRealtime(this[1]))
        }
    }

    override fun insert(row: SessionRow): Int {
        return sql.execReturningId("INSERT INTO sessions (start_epoch) VALUES ('${row.startEpoch.toEpochMilliseconds()}') RETURNING id;")
    }

    fun create(now: String): Int {
        return sql.execReturningId("INSERT INTO sessions (start_epoch) VALUES ('$now') RETURNING id;")
    }
}
