package cli.command

import cli.OptSpec
import cli.ParsedArgs
import cli.command.Command
import db.StorageLayer

data object History : SubcommandGroup(
    subcommands = listOf(HistoryList())
) {
    override val names: Set<String>
        get() = setOf("history")

    override val cmdHelp: String
        get() = "Mange terminal history"

    override fun execute(args: ParsedArgs) {
        StorageLayer.load()
        super.execute(args)
    }
}