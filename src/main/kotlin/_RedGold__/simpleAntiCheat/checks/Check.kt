package _RedGold__.simpleAntiCheat.checks

import _RedGold__.simpleAntiCheat.players.ACPlayer
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.scheduler.BukkitTask

abstract class Check(private val plugin: JavaPlugin, protected val player: ACPlayer) {
    abstract val checkName: String
    abstract val setbackViolation: Long
    abstract val resetVLTime: Long

    private var bukkitVLResetTask: BukkitTask? = null

    private var lastVLTime = 0L
    var violation = 0L
        private set
    var isEnable: Boolean = true

    private fun vlResetTask() {
        bukkitVLResetTask?.cancel()

        bukkitVLResetTask = Bukkit.getScheduler().runTaskLater(plugin, Runnable {
            val elapsed  = System.currentTimeMillis() - resetVLTime
            if (elapsed < resetVLTime * 1000L) return@Runnable

            lastVLTime = 0
            violation = 0
        }, resetVLTime * 20L)
    }

    protected fun flag(): Boolean {
        if (!isEnable) return false

        violation++
        lastVLTime = System.currentTimeMillis()
        vlResetTask()

        player.playerFlag(this)

        return violation % setbackViolation == 0L
    }

    protected fun setback() {
        if (!isEnable) return

        player.playerSetback()
    }

    protected fun flagAndSetback() {
        if (flag()) setback()
    }
}