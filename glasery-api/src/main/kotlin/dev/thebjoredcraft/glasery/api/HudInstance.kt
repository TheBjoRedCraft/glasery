package dev.thebjoredcraft.glasery.api

import dev.thebjoredcraft.glasery.api.theme.HudTheme
import net.kyori.adventure.identity.Identified
import java.util.*

private val service = requiredService<HudInstance>()

interface HudInstance {
    var theme: HudTheme

    fun hud(viewer: UUID): Hud

    fun hudOrNull(viewer: UUID): Hud?

    fun remove(viewer: UUID)

    companion object : HudInstance by service {
        val instance: HudInstance get() = service
    }
}

val Identified.hud: Hud
    get() = HudInstance.hud(identity().uuid())
