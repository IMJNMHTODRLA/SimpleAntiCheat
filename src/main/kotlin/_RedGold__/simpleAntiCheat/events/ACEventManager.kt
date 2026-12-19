package _RedGold__.simpleAntiCheat.events

import _RedGold__.simpleAntiCheat.SimpleAC
import _RedGold__.simpleAntiCheat.events.behaviors.*
import com.github.retrooper.packetevents.event.*
import com.github.retrooper.packetevents.protocol.packettype.PacketType
import com.github.retrooper.packetevents.protocol.player.User
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientVehicleMove

class ACEventManager : PacketListenerAbstract(PacketListenerPriority.LOW) {
    private val playerPositionEvents = mutableSetOf<PlayerPositionEvent>()
    private val vehiclePositionEvents = mutableSetOf<VehiclePositionEvent>()

    fun addEvents(it: Any) {
        if (it is PlayerPositionEvent) playerPositionEvents.add(it)
        if (it is VehiclePositionEvent) vehiclePositionEvents.add(it)
    }

    override fun onUserLogin(event: UserLoginEvent) {
        SimpleAC.instance.playerManager.add(event.user)
    }

    override fun onUserDisconnect(event: UserDisconnectEvent) {
        val user = event.user?: return
        val uuid = user.uuid?: return

        SimpleAC.instance.playerManager.remove(uuid)
    }

    override fun onPacketReceive(event: PacketReceiveEvent) {
        when (event.packetType) {
            PacketType.Play.Client.PLAYER_POSITION,
            PacketType.Play.Client.PLAYER_POSITION_AND_ROTATION ->
                onPositionReceive(event.user, WrapperPlayClientPlayerPosition(event))

            PacketType.Play.Client.VEHICLE_MOVE ->
                onVehiclePositionReceive(event.user, WrapperPlayClientVehicleMove(event))
        }
    }

    fun onPositionReceive(user: User, wrapper: WrapperPlayClientPlayerPosition) {
        for (event in playerPositionEvents)
            event.onPositionReceive(user, wrapper)
    }

    fun onVehiclePositionReceive(user: User, wrapper: WrapperPlayClientVehicleMove) {
        for (event in vehiclePositionEvents)
            event.onVehiclePositionReceive(user, wrapper)
    }
}