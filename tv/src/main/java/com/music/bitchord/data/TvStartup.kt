package com.music.bitchord.data

import android.content.Context
import androidx.startup.Initializer
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.data.settings.OutputPcmMode
import com.music.bitchord.data.settings.TvSettings
import com.music.bitchord.data.sources.DeviceCodecs
import com.music.bitchord.ui.player.CanvasPlaybackLimits
import com.music.bitchord.ui.tv.DeviceType
import com.music.bitchord.ui.tv.audio.TvSpatialAudioEngine

class TvStartup : Initializer<Unit> {
    override fun create(context: Context) {
        TvSettings.init(context)
        TvUsbMusic.install()
        if (DeviceType.isTv(context)) {
            CanvasPlaybackLimits.maxFrameRate = 24
            // Permite passthrough HDMI/eARC de E-AC-3 JOC (Dolby Atmos) hacia la barra aunque la TV no tenga decoder local
            DeviceCodecs.forced = true
            // Apaga el virtualizador 3D falso por defecto para no ensuciar Atmos ni FLAC 24-bit
            TvSettings.setSpatialAudioEnabled(false)
            TvSpatialAudioEngine.setEnabled(false)
            // Fuerza PCM Float 32-bit para preservar rango dinámico en FLAC Hi-Res 24-bit
            AppSettings.outputPcmMode.value = OutputPcmMode.FLOAT_32
        }
    }

    override fun dependencies(): List<Class<out Initializer<*>>> = emptyList()
}
