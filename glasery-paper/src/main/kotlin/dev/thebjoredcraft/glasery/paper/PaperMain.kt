package dev.thebjoredcraft.glasery.paper

import dev.thebjoredcraft.glasery.paper.listener.HudConnectionListener
import io.papermc.paper.threadedregions.scheduler.ScheduledTask
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import java.util.concurrent.TimeUnit

val plugin get() = JavaPlugin.getPlugin(PaperMain::class.java)

class PaperMain : JavaPlugin() {
    private var tickTask: ScheduledTask? = null

    override fun onEnable() {
        Bukkit.getPluginManager().registerEvents(HudConnectionListener, this)
        Bukkit.getOnlinePlayers().forEach { PaperHudInstance.INSTANCE.handleJoin(it.uniqueId) }

        tickTask = Bukkit.getAsyncScheduler().runAtFixedRate(
            this, { PaperHudInstance.INSTANCE.tick() }, 50, 50,
            TimeUnit.MILLISECONDS
        )
    }

    override fun onDisable() {
        tickTask?.cancel()
        tickTask = null

        Bukkit.getOnlinePlayers().forEach { PaperHudInstance.INSTANCE.remove(it.uniqueId) }
    }
}
