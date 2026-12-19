package _RedGold__.simpleAntiCheat.events.behaviors

import com.github.retrooper.packetevents.protocol.player.User
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientVehicleMove

interface VehiclePositionEvent {
    fun onVehiclePositionReceive(user: User, wrapper: WrapperPlayClientVehicleMove)
}