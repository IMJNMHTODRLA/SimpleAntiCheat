package _RedGold__.simpleAntiCheat.players

import _RedGold__.simpleAntiCheat.SimpleAC
import net.kyori.adventure.sound.Sound
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.InventoryHolder
import org.bukkit.inventory.ItemStack

class ACPlayerSettingsHolder(val owner: Player, val settings: ACPlayerSettings) : InventoryHolder {
    companion object {
        fun openInventory(owner: Player): Boolean {
            val uuid = owner.uniqueId
            val acPlayer = SimpleAC.instance.playerManager.get(uuid)?: return false

            ACPlayerSettingsHolder(owner, acPlayer.settings)
            return true
        }
    }

    val clickSound = Sound.sound(
        org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING,
        Sound.Source.MASTER,
        1.0f, 2.0f
    )

    private val inventory: Inventory = Bukkit.createInventory(this, 9, "안티치트 메시지 설정")
    override fun getInventory() = inventory

    private val mini = MiniMessage.miniMessage()

    private var flagItem = ItemStack(Material.BOOK, 1).apply {
        val displayName = mini.deserialize("<white><bold><italic:false>플래그 시 메시지 표시 여부")
        itemMeta = itemMeta.apply { customName(displayName) }
    }

    private var setbackItem = ItemStack(Material.BOOK, 1).apply {
        val displayName = mini.deserialize("<white><bold><italic:false>셋백 시 메시지 표시 여부")
        itemMeta = itemMeta.apply { customName(displayName) }
    }

    private fun refresh(item: ItemStack, setting: Boolean) {
        val metadata = item.itemMeta

        val lore = if (setting)
            mini.deserialize("<reset><green><bold><italic:false>[ <white>활성화 <green>]")
        else
            mini.deserialize("<reset><red><bold><italic:false>[ <white>비활성화 <red>]")

        metadata.lore(listOf(Component.empty(), lore))
        item.itemMeta = metadata
    }

    fun refreshAll() {
        refresh(flagItem, settings.sendFlagMessage)
        refresh(setbackItem, settings.sendSetbackMessage)

        inventory.setItem(3, flagItem)
        inventory.setItem(5, setbackItem)
    }

    init {
        refreshAll()

        owner.openInventory(inventory)
        owner.playSound(clickSound)
    }
}

object ACPlayerSettingsListener : Listener {
    @EventHandler
    fun onInventoryClick(event: InventoryClickEvent) {
        val holder = event.inventory.holder as? ACPlayerSettingsHolder?: return

        event.isCancelled = true

        when(val slot = event.slot) {
            in 3..5 -> {
                when(slot) {
                    3 -> holder.settings.sendFlagMessage = !holder.settings.sendFlagMessage
                    5 -> holder.settings.sendSetbackMessage = !holder.settings.sendSetbackMessage
                }

                holder.owner.playSound(holder.clickSound)
            }
        }

        holder.refreshAll()
        holder.owner.updateInventory()
    }
}