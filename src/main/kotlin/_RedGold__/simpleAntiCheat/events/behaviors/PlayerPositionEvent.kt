package _RedGold__.simpleAntiCheat.events.behaviors

import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPosition

interface PlayerPositionEvent {
    fun onPositionReceive(wrapper: WrapperPlayClientPlayerPosition)
}