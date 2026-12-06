package dev.thebjoredcraft.glasery.core

import dev.thebjoredcraft.glasery.api.Hud
import dev.thebjoredcraft.glasery.api.HudInstance
import dev.thebjoredcraft.glasery.api.theme.HudTheme
import dev.thebjoredcraft.glasery.core.platform.HudPlatform
import java.util.*
import java.util.concurrent.ConcurrentHashMap

abstract class AbstractHudInstance : HudInstance {
    protected abstract val platform: HudPlatform

    private val huds = ConcurrentHashMap<UUID, HudImpl>()

    @Volatile
    override var theme: HudTheme = HudTheme()
        set(value) {
            field = value
            huds.values.forEach(HudImpl::refresh)
        }

    override fun hud(viewer: UUID): Hud = huds.computeIfAbsent(viewer) { HudImpl(it, this) }
    override fun hudOrNull(viewer: UUID): Hud? = huds[viewer]

    override fun remove(viewer: UUID) {
        huds.remove(viewer)?.hide()
    }

    fun flush(hud: HudImpl) {
        val audience = platform.viewer(hud.viewer) ?: return
        hud.flush(audience, theme, platform.hands(hud.viewer))
    }

    fun tick() {
        huds.values.forEach(::flush)
    }

    fun handleJoin(viewer: UUID) {
        huds[viewer]?.invalidate()
    }

    fun handleQuit(viewer: UUID) {
        huds.remove(viewer)
    }
}
