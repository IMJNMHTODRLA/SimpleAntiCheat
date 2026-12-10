package _RedGold__.simpleAntiCheat.events

import _RedGold__.simpleAntiCheat.SimpleAC
import _RedGold__.simpleAntiCheat.events.behaviors.*
import com.github.retrooper.packetevents.event.*
import com.github.retrooper.packetevents.protocol.packettype.PacketType
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition

class ACEventManager : PacketListenerAbstract(PacketListenerPriority.LOW) {
    private val playerPositionEvents = mutableSetOf<PlayerPositionEvent>()

    init {

    }

    fun addEvents(it: Any) {
        if (it is PlayerPositionEvent) playerPositionEvents.add(it)
    }

    override fun onUserLogin(event: UserLoginEvent) {
        SimpleAC.instance.playerManager.add(event.user)
    }

    override fun onUserDisconnect(event: UserDisconnectEvent) {
        SimpleAC.instance.playerManager.remove(event.user.uuid)
    }

    override fun onPacketReceive(event: PacketReceiveEvent) {
        if (event.packetType == PacketType.Play.Client.PLAYER_POSITION || event.packetType == PacketType.Play.Client.PLAYER_POSITION_AND_ROTATION)
            onPositionReceive(WrapperPlayClientPlayerPosition(event))
    }

    fun onPositionReceive(wrapper: WrapperPlayClientPlayerPosition) {
        for (event in playerPositionEvents)
            event.onPositionReceive(wrapper)
   }
}