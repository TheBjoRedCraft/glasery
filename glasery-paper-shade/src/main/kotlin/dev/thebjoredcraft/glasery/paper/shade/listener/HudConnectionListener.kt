package dev.thebjoredcraft.glasery.paper.shade.listener

import dev.thebjoredcraft.glasery.paper.shade.platform.PaperShadeHudInstance
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent

internal object HudConnectionListener : Listener {
    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        PaperShadeHudInstance.INSTANCE.handleJoin(event.player.uniqueId)
    }

    @EventHandler
    fun onQuit(event: PlayerQuitEvent) {
        PaperShadeHudInstance.INSTANCE.handleQuit(event.player.uniqueId)
    }
}
