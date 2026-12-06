package dev.thebjoredcraft.glasery.core.platform

import net.kyori.adventure.audience.Audience
import java.util.*

interface HudPlatform {
    fun viewer(uuid: UUID): Audience?

    fun hands(uuid: UUID): HudHands
}
