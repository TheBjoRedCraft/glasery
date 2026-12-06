package dev.thebjoredcraft.glasery.paper.shade.listener

import dev.thebjoredcraft.glasery.paper.shade.platform.PaperShadeHudInstance
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent

internal object HudConnectionListener : Listener {
    @EventHandler(priority = EventPriority.LOWEST)
    fun onJoin(event: PlayerJoinEvent) {
        PaperShadeHudInstance.INSTANCE.handleJoin(event.player.uniqueId)
    }

    @EventHandler(priority = EventPriority.MONITOR)
    fun onQuit(event: PlayerQuitEvent) {
        PaperShadeHudInstance.INSTANCE.handleQuit(event.player.uniqueId)
    }
}
