package dev.thebjoredcraft.glasery.paper.shade

import dev.thebjoredcraft.glasery.paper.shade.listener.HudConnectionListener
import dev.thebjoredcraft.glasery.paper.shade.platform.PaperShadeHudInstance
import io.papermc.paper.threadedregions.scheduler.ScheduledTask
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import java.util.concurrent.TimeUnit

class GlaseryShadeInstance(val plugin: JavaPlugin) {
    private var tickTask: ScheduledTask? = null

    fun enable() {
        Bukkit.getPluginManager().registerEvents(HudConnectionListener, plugin)
        Bukkit.getOnlinePlayers().forEach { PaperShadeHudInstance.INSTANCE.handleJoin(it.uniqueId) }

        tickTask = Bukkit.getAsyncScheduler().runAtFixedRate(
            plugin, { PaperShadeHudInstance.INSTANCE.tick() }, 50, 50,
            TimeUnit.MILLISECONDS
        )
    }

    fun disable() {
        tickTask?.cancel()
        tickTask = null

        Bukkit.getOnlinePlayers().forEach { PaperShadeHudInstance.INSTANCE.remove(it.uniqueId) }
    }
}