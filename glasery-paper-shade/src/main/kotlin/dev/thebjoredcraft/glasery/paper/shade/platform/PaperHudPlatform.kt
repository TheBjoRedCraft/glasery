package dev.thebjoredcraft.glasery.paper.shade.platform

import dev.thebjoredcraft.glasery.core.platform.HudHands
import dev.thebjoredcraft.glasery.core.platform.HudPlatform
import org.bukkit.Bukkit
import org.bukkit.inventory.MainHand
import java.util.*

internal object PaperHudPlatform : HudPlatform {
    override fun viewer(uuid: UUID) = Bukkit.getPlayer(uuid)?.takeIf { it.isOnline }

    override fun hands(uuid: UUID): HudHands {
        val player = Bukkit.getPlayer(uuid) ?: return HudHands.DEFAULT
        return HudHands(
            leftHanded = player.mainHand == MainHand.LEFT,
            offhandOccupied = !player.inventory.itemInOffHand.isEmpty,
        )
    }
}
