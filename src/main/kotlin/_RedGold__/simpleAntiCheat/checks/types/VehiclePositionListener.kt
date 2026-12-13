package _RedGold__.simpleAntiCheat.checks.types

import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientVehicleMove

interface VehiclePositionListener {
    fun onVehiclePositionReceive(event: WrapperPlayClientVehicleMove)
}