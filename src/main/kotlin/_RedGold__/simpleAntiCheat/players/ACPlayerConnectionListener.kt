package _RedGold__.simpleAntiCheat.players

import com.github.retrooper.packetevents.event.PacketListenerAbstract
import com.github.retrooper.packetevents.event.UserDisconnectEvent
import com.github.retrooper.packetevents.event.UserLoginEvent

class ACPlayerConnectionListener : PacketListenerAbstract() {
    override fun onUserLogin(event: UserLoginEvent) {
        ACPlayerManager.add(event.user)
    }

    override fun onUserDisconnect(event: UserDisconnectEvent) {
        ACPlayerManager.remove(event.user.uuid)
    }
}