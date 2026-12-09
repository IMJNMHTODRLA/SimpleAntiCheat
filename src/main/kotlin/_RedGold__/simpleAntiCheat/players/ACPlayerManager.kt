package _RedGold__.simpleAntiCheat.players

import com.github.retrooper.packetevents.protocol.player.User
import java.util.UUID

object ACPlayerManager {
    private val players: MutableMap<UUID, ACPlayer> = mutableMapOf()

    fun add(user: User) = players.put(user.uuid, ACPlayer(user))
    fun remove(uuid: UUID) = players.remove(uuid)

    fun get(uuid: UUID) = players[uuid]

    fun update() {
        players.values.forEach {
            it.update()
        }
    }
}