package dev.thebjoredcraft.glasery.paper.shade.platform

import com.google.auto.service.AutoService
import dev.thebjoredcraft.glasery.api.HudInstance
import dev.thebjoredcraft.glasery.core.AbstractHudInstance
import dev.thebjoredcraft.glasery.core.platform.HudPlatform
import net.kyori.adventure.util.Services

@AutoService(HudInstance::class)
class PaperShadeHudInstance : AbstractHudInstance(), Services.Fallback {
    override val platform: HudPlatform = PaperHudPlatform

    companion object {
        val INSTANCE get() = HudInstance.instance as PaperShadeHudInstance
    }
}
