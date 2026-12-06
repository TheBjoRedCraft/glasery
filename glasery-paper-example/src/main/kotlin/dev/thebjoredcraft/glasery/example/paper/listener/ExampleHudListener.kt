package dev.thebjoredcraft.glasery.example.paper.listener

import dev.thebjoredcraft.glasery.example.paper.hud.ExampleHud
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent

object ExampleHudListener : Listener {
    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        ExampleHud.apply(event.player)
    }
}
