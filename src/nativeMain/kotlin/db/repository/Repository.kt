package db.repository

import model.db.Row

/**
 * A repository owns access to a single table/entity: reading, writing, and mapping raw
 * SQLite rows into domain models.
 *
 * T is the parsed data type
 * K is the PK type for the table
 */
sealed interface Repository<T : Row<K>, K : Comparable<K>> {
    fun all(): List<T>
    fun delete(id: K)
    fun select(id: K): T
    fun insert(row: T): K
}