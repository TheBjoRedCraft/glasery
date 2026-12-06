package dev.thebjoredcraft.glasery.api

import net.kyori.adventure.text.Component

data class HudElement(
    val id: String,
    val line: Int,
    val position: Int,
    val content: Component,
    val background: Boolean = true,
    val slot: DisplaySlot = DisplaySlot.BOSSBAR,
) {
    init {
        require(id.isNotBlank()) { "HUD element id must not be blank" }
    }
}
