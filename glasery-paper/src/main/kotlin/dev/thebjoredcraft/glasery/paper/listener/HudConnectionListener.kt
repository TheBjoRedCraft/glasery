package dev.thebjoredcraft.glasery.paper.listener

import dev.thebjoredcraft.glasery.paper.PaperHudInstance
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent

object HudConnectionListener : Listener {
    @EventHandler(priority = EventPriority.LOWEST)
    fun onJoin(event: PlayerJoinEvent) {
        PaperHudInstance.INSTANCE.handleJoin(event.player.uniqueId)
    }

    @EventHandler(priority = EventPriority.MONITOR)
    fun onQuit(event: PlayerQuitEvent) {
        PaperHudInstance.INSTANCE.handleQuit(event.player.uniqueId)
    }
}
