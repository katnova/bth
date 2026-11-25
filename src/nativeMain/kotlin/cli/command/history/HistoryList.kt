package cli.command

import cli.OptSpec
import cli.ParsedArgs
import db.StorageLayer
import db.repository.HistoryRepository

data class HistoryList(private val repository: () -> HistoryRepository = { StorageLayer.nSqlite.history }) : Command {
    override val names: Set<String>
        get() = setOf("list")

    override val cmdHelp: String
        get() = "List all history records"

    override val spec: List<OptSpec<*>>
        get() = emptyList()

    override fun execute(args: ParsedArgs) {
        repository().all().forEach { println(it) }
    }
}