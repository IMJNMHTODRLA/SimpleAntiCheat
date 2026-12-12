package _RedGold__.simpleAntiCheat.commands

import _RedGold__.simpleAntiCheat.players.ACPlayerSettingsHolder
import org.bukkit.command.Command
import org.bukkit.command.CommandSender
import org.bukkit.command.TabExecutor
import org.bukkit.entity.Player

object ACPlayerCommand : TabExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        val player = sender as? Player?: return false
        val arg0 = args.getOrNull(0)?: return false

        when(arg0) {
            "settings" -> return ACPlayerSettingsHolder.openInventory(player)
        }

        return false
    }

    override fun onTabComplete(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): List<String> {
        if (args.size == 1) return listOf("settings")
        return emptyList()
    }
}