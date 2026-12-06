package dev.thebjoredcraft.glasery.api

import dev.thebjoredcraft.glasery.api.theme.HudTheme
import net.kyori.adventure.identity.Identified
import java.util.*

private val service = requiredService<SurfHud>()

interface SurfHud {
    var theme: HudTheme

    fun hud(viewer: UUID): Hud

    fun hudOrNull(viewer: UUID): Hud?

    fun remove(viewer: UUID)

    companion object : SurfHud by service {
        val instance: SurfHud get() = service
    }
}

val Identified.hud: Hud
    get() = SurfHud.hud(identity().uuid())
