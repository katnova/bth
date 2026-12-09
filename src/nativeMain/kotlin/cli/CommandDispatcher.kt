package cli

import cli.command.Command
import exception.UnknownArgumentException
import util.logWarn

object CommandDispatcher {
    fun execute(args: Array<String>) {
        val name = args.firstOrNull() ?: throw UnknownArgumentException(
            "No command specified. Run 'bth help' for usage."
        )

        val command = Command.entries.firstOrNull { name in it.names }
        if (command == null) {
            logWarn("Unknown command `$name`: ${args.joinToString()}", true)
            return
        }

        val rest = args.drop(1)
        if (rest.contains("--help")) {
            val path = findHelpPath(command, rest)
            println(path.last().usage(parents = path.dropLast(1)))
            return
        }

        val tokens = Tokenizer().tokenize(rest.toTypedArray())
        when (val result = Binder.bind(tokens, command.spec)) {
            is ParseResult.Success -> command.execute(result.value)
            is ParseResult.Failure -> throw result.exception
        }
    }

    fun findHelpPath(root: Command, rest: List<String>): List<Command> {
        val path = mutableListOf(root)
        for (token in rest) {
            if (token == "--help") break
            path += path.last().subcommands.firstOrNull { token in it.names } ?: break
        }
        return path
    }
}
