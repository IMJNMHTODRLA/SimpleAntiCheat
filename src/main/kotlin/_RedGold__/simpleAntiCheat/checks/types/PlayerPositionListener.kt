package _RedGold__.simpleAntiCheat.checks.types

import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition

interface PlayerPositionListener {
    fun onPositionReceive(event: WrapperPlayClientPlayerPosition)
}