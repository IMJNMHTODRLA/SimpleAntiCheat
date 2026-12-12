package _RedGold__.simpleAntiCheat

import _RedGold__.simpleAntiCheat.commands.ACPlayerAdminCommand
import _RedGold__.simpleAntiCheat.commands.ACPlayerCommand
import _RedGold__.simpleAntiCheat.players.ACPlayerSettingsListener
import org.bukkit.plugin.java.JavaPlugin

class SimpleAntiCheat : JavaPlugin() {
    override fun onEnable() {
        server.pluginManager.registerEvents(ACPlayerSettingsListener, this)

        getCommand("ac")?.apply {
            setExecutor(ACPlayerCommand)
            tabCompleter = ACPlayerCommand
        }

        getCommand("ac_admin")?.apply {
            setExecutor(ACPlayerAdminCommand)
            tabCompleter = ACPlayerAdminCommand
        }

        SimpleAC.init(this)
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}
