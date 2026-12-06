package dev.thebjoredcraft.glasery.example.paper

import dev.thebjoredcraft.glasery.example.paper.hud.ExampleHud
import dev.thebjoredcraft.glasery.example.paper.listener.ExampleHudListener
import io.papermc.paper.threadedregions.scheduler.ScheduledTask
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import java.util.concurrent.TimeUnit

val plugin get() = JavaPlugin.getPlugin(PaperExampleMain::class.java)

class PaperExampleMain : JavaPlugin() {
    private var updateTask: ScheduledTask? = null

    override fun onEnable() {
        Bukkit.getPluginManager().registerEvents(ExampleHudListener, this)
        //  hudExampleCommand()

        Bukkit.getOnlinePlayers().forEach(ExampleHud::apply)

        updateTask = Bukkit.getAsyncScheduler().runAtFixedRate(
            this, { ExampleHud.update() }, 500, 500,
            TimeUnit.MILLISECONDS
        )
    }

    override fun onDisable() {
        updateTask?.cancel()
        updateTask = null
    }
}
