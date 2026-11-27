package app.seb3thehacker.gearslip.audio

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Gearslip muted the phone while the car's Bluetooth music was the phone's output. The car hung
 * up Bluetooth a second later, the phone went back to its own speaker, unmuted, and the song
 * played on the phone and in the car at once. While the car is fed, a phone found unmuted after
 * its output changes is muted again; one Gearslip never muted is left as it is.
 */
class KeepPhoneMutedTest {

    @Test
    fun unmutedAfterTheOutputChangedIsMutedAgain() {
        assertTrue(AudioCaptureService.muteAgain(mutedByGearslip = true, streamMuted = false))
    }

    @Test
    fun stillMutedNeedsNothing() {
        assertFalse(AudioCaptureService.muteAgain(mutedByGearslip = true, streamMuted = true))
    }

    @Test
    fun aPhoneGearslipNeverMutedIsLeftAlone() {
        // The mute failed at the start, or the capture is winding down: not Gearslip's to touch.
        assertFalse(AudioCaptureService.muteAgain(mutedByGearslip = false, streamMuted = false))
    }
}
