package com.example.audio

import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.sin

class SoundSynthesizer {
    private val sampleRate = 22050
    private val scope = CoroutineScope(Dispatchers.Default)

    /**
     * Plays a synthesized gunshot sound.
     * Combines white noise with a fast exponential volume decay.
     */
    fun playGunshot() {
        scope.launch {
            try {
                val durationMs = 400
                val numSamples = (sampleRate * durationMs) / 1000
                val buffer = ShortArray(numSamples)
                
                for (i in 0 until numSamples) {
                    val t = i.toFloat() / sampleRate
                    // White noise in range -1.0 to 1.0
                    val noise = (Math.random() * 2.0 - 1.0).toFloat()
                    // Exponential decay
                    val envelope = Math.exp(-6.0 * i / numSamples).toFloat()
                    buffer[i] = (noise * envelope * Short.MAX_VALUE).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                }

                playBuffer(buffer)
            } catch (e: Exception) {
                Log.e("SoundSynthesizer", "Error playing gunshot", e)
            }
        }
    }

    /**
     * Plays a high-pitched bomb tick beep.
     */
    fun playBombTick() {
        scope.launch {
            try {
                val durationMs = 60
                val frequency = 1800.0 // Hz
                val numSamples = (sampleRate * durationMs) / 1000
                val buffer = ShortArray(numSamples)

                for (i in 0 until numSamples) {
                    val t = i.toDouble() / sampleRate
                    val sine = sin(2.0 * Math.PI * frequency * t)
                    // Apply linear fade-out to prevent clicks
                    val fadeOut = (numSamples - i).toDouble() / numSamples
                    buffer[i] = (sine * fadeOut * 0.5 * Short.MAX_VALUE).toInt().toShort()
                }

                playBuffer(buffer)
            } catch (e: Exception) {
                Log.e("SoundSynthesizer", "Error playing bomb tick", e)
            }
        }
    }

    /**
     * Plays a door slam/explosion effect.
     * Uses low frequency noise and heavy decay.
     */
    fun playDoorSlam() {
        scope.launch {
            try {
                val durationMs = 600
                val numSamples = (sampleRate * durationMs) / 1000
                val buffer = ShortArray(numSamples)

                for (i in 0 until numSamples) {
                    // Low pass filtered-like random noise
                    var noise = 0.0
                    for (j in 0..3) {
                        noise += (Math.random() * 2.0 - 1.0)
                    }
                    noise /= 4.0
                    val envelope = Math.exp(-4.0 * i / numSamples).toFloat()
                    buffer[i] = (noise * envelope * 0.8 * Short.MAX_VALUE).toInt().toShort()
                }

                playBuffer(buffer)
            } catch (e: Exception) {
                Log.e("SoundSynthesizer", "Error playing door slam", e)
            }
        }
    }

    /**
     * Plays the dramatic finale chord "DAN-DA-RAN-DANDAN-DAN!" programmatically.
     * It queues up several synthetic bass-rich chord hits.
     */
    fun playFinalChord() {
        scope.launch {
            try {
                // We construct the entire riff as a single continuous sound buffer!
                // Beats:
                // 1. DAN: Low chord (A2 = 110Hz, C#3 = 138Hz, E3 = 164Hz) - 350ms
                // 2. pause: 50ms
                // 3. DA: Low chord - 150ms
                // 4. pause: 50ms
                // 5. RAN: Low chord - 350ms
                // 6. pause: 100ms
                // 7. DAN: Low chord - 150ms
                // 8. pause: 50ms
                // 9. DAN: Low chord - 150ms
                // 10. pause: 50ms
                // 11. DAN: Loud, heavy chord with metallic noise - 700ms

                val beats = listOf(
                    Beat(350, listOf(110.0, 138.0, 164.0), 0.7f), // DAN
                    Beat(50, emptyList(), 0f),                    // pause
                    Beat(150, listOf(110.0, 138.0, 164.0), 0.7f), // DA
                    Beat(50, emptyList(), 0f),                    // pause
                    Beat(350, listOf(98.0, 123.0, 146.0), 0.7f),  // RAN (G2, B2, D3)
                    Beat(100, emptyList(), 0f),                   // pause
                    Beat(150, listOf(110.0, 138.0, 164.0), 0.7f), // DAN
                    Beat(50, emptyList(), 0f),                    // pause
                    Beat(150, listOf(110.0, 138.0, 164.0), 0.7f), // DAN
                    Beat(50, emptyList(), 0f),                    // pause
                    Beat(700, listOf(82.0, 123.0, 164.0), 0.9f, true) // DAN (Heavy E2, B2, E3 + distorted noise)
                )

                val totalDurationMs = beats.sumOf { it.durationMs }
                val numSamples = (sampleRate * totalDurationMs) / 1000
                val finalBuffer = ShortArray(numSamples)

                var currentSampleIndex = 0
                for (beat in beats) {
                    val beatSamples = (sampleRate * beat.durationMs) / 1000
                    for (i in 0 until beatSamples) {
                        if (currentSampleIndex >= numSamples) break
                        
                        if (beat.frequencies.isEmpty()) {
                            finalBuffer[currentSampleIndex] = 0
                        } else {
                            val t = i.toDouble() / sampleRate
                            var waveValue = 0.0
                            
                            // Sum the sine waves for the chord
                            for (freq in beat.frequencies) {
                                waveValue += sin(2.0 * Math.PI * freq * t)
                                // Add second harmonic for a richer brass/synth sound
                                waveValue += 0.4 * sin(4.0 * Math.PI * freq * t)
                            }
                            
                            // Normalize
                            waveValue /= beat.frequencies.size
                            
                            // Add distortion noise if requested
                            if (beat.isDistorted) {
                                val noise = (Math.random() * 2.0 - 1.0) * 0.3
                                waveValue = (waveValue + noise).coerceIn(-1.0, 1.0)
                            }

                            // Apply volume envelope (slight fade out in each note to make them separate)
                            val envelope = if (beat.isDistorted) {
                                Math.exp(-2.0 * i / beatSamples) // Longer decay
                            } else {
                                (beatSamples - i).toDouble() / beatSamples // Linear decay
                            }

                            finalBuffer[currentSampleIndex] = (waveValue * envelope * beat.volume * Short.MAX_VALUE).toInt().toShort()
                        }
                        currentSampleIndex++
                    }
                }

                playBuffer(finalBuffer)
            } catch (e: Exception) {
                Log.e("SoundSynthesizer", "Error playing final chord", e)
            }
        }
    }

    private fun playBuffer(buffer: ShortArray) {
        val minBufferSize = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        )
        
        val track = AudioTrack(
            AudioManager.STREAM_MUSIC,
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
            buffer.size * 2, // 2 bytes per short
            AudioTrack.MODE_STATIC
        )

        track.write(buffer, 0, buffer.size)
        track.play()
        
        // Schedule release of AudioTrack after playback is complete
        scope.launch {
            val playDurationMs = (buffer.size * 1000L) / sampleRate
            kotlinx.coroutines.delay(playDurationMs + 100)
            try {
                track.stop()
                track.release()
            } catch (ignored: Exception) {}
        }
    }

    private data class Beat(
        val durationMs: Int,
        val frequencies: List<Double>,
        val volume: Float,
        val isDistorted: Boolean = false
    )
}
