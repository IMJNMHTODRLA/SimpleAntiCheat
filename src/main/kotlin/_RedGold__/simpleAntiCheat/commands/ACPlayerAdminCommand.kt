package _RedGold__.simpleAntiCheat.commands

import _RedGold__.simpleAntiCheat.SimpleAC
import org.bukkit.Bukkit
import org.bukkit.command.Command
import org.bukkit.command.CommandSender
import org.bukkit.command.TabExecutor

object ACPlayerAdminCommand : TabExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        val arg0 = args.getOrNull(0)?: return false
        val arg1 = args.getOrNull(1)?: return false

        val other = Bukkit.getPlayer(arg0)?: return false
        val acPlayer = SimpleAC.instance.playerManager.get(other.uniqueId)?: return false

        when(arg1) {
            "enable" -> acPlayer.checkManager.setAllEnableType(true)
            "disable" -> acPlayer.checkManager.setAllEnableType(false)
        }

        return true
    }

    override fun onTabComplete(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): List<String> {
        if (args.size == 1) {
            val suggestions = Bukkit.getOnlinePlayers().map { it.name }
            return suggestions.filter {
                it.startsWith(args[0], ignoreCase = true)
            }
        }

        if (args.size == 2) {
            val suggestions = listOf("enable", "disable")
            return suggestions.filter {
                it.startsWith(args[1], ignoreCase = true)
            }
        }

        return emptyList()
    }
}