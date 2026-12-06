package dev.thebjoredcraft.glasery.paper

import com.google.auto.service.AutoService
import dev.thebjoredcraft.glasery.api.SurfHud
import dev.thebjoredcraft.glasery.core.AbstractSurfHud
import dev.thebjoredcraft.glasery.core.platform.HudPlatform
import net.kyori.adventure.util.Services

@AutoService(SurfHud::class)
class PaperSurfHud : AbstractSurfHud(), Services.Fallback {
    override val platform: HudPlatform = PaperHudPlatform

    companion object {
        val INSTANCE get() = SurfHud.instance as PaperSurfHud
    }
}
