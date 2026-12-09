package cli.command

import cli.OptSpec
import cli.ParsedArgs

sealed interface Command {
    val names: Set<String>
    val cmdHelp: String
    val spec: List<OptSpec<*>>

    val subcommands: List<Command>
        get() = spec.filterIsInstance<OptSpec.Subcommands>().flatMap { it.commands }

    fun execute(args: ParsedArgs)

    fun prettyNames(): String {
        return if(names.size > 1) {
            "[${names.joinToString(", ")}]"
        } else {
            names.joinToString(", ")
        }
    }

    /** Auto-generates from [spec], so `--help` output can never drift from what's actually accepted. */
    fun usage(parents: List<Command> = emptyList()): String {
        val fullName = (parents.map { it.names.first() } + prettyNames()).joinToString(" ")
        val hasSubcommands = subcommands.isNotEmpty()

        val optionsSection = spec.filter { it !is OptSpec.Subcommands }.joinToString("\n") {
            when (it) {
                is OptSpec.Flag -> "  --${it.name} - ${it.help}"
                is OptSpec.Value<*> -> {
                    val req = if (it.isRequired) '*' else ' '
                    "  $req --${it.name} <value> - ${it.help}"
                }

                is OptSpec.Subcommands -> "" // Filtered out, but for exhaustiveness
            }
        }

        val hasOptions = optionsSection.isNotBlank()

        val usageLine =
            "bth $fullName ${if (hasOptions) "[OPTIONS]" else if (hasSubcommands) "<COMMAND>" else ""}"

        val commandsSection = if (hasSubcommands) {
            "\nCommands:\n" + subcommands.joinToString("\n") {
                "  ${it.prettyNames().padEnd(10)} - ${it.cmdHelp}"
            } + "\n"
        } else ""


        val optionsString = """
${"\n"}Options:
$optionsSection

* - Indicates required arg            
        """.trimIndent()

        return """
$cmdHelp

Usage: $usageLine
$commandsSection${if (hasOptions) optionsString else ""}""".trimIndent()
    }

    companion object {
        val entries: List<Command> =
            listOf(Version, Preexec, Precmd, Shell, Tui, Config, Session, Bookmark, History, Help)
    }
}
