package com.giraoos.easteregg

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var tapCount = 0
    private var sunsetUnlocked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val root = findViewById<View>(R.id.rootEgg)
        val badge = findViewById<View>(R.id.badgeContainer)
        val badgeNumber = findViewById<TextView>(R.id.tvBadgeNumber)
        val title = findViewById<TextView>(R.id.tvTitle)
        val subtitle = findViewById<TextView>(R.id.tvSubtitle)
        val ring1 = findViewById<View>(R.id.ring1)
        val ring2 = findViewById<View>(R.id.ring2)

        badge.setOnClickListener {
            tapCount++
            it.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)

            // Elastic pop + spin
            badge.scaleX = 0.88f
            badge.scaleY = 0.88f
            badge.animate()
                .scaleX(1f)
                .scaleY(1f)
                .rotationBy(72f)
                .setDuration(380)
                .setInterpolator(OvershootInterpolator(2.2f))
                .start()

            // Pulse rings
            pulseRing(ring1, 0L)
            pulseRing(ring2, 120L)

            if (tapCount == 5 && !sunsetUnlocked) {
                sunsetUnlocked = true
                root.setBackground(
                    GradientDrawable(
                        GradientDrawable.Orientation.TOP_BOTTOM,
                        intArrayOf(
                            Color.parseColor("#FF1A0B2E"),
                            Color.parseColor("#FF7A284B"),
                            Color.parseColor("#FFEB7A47")
                        )
                    )
                )
                badgeNumber.text = "G"
                title.text = "Cabo Girão"
                subtitle.text = "32°39'25\"N · 17°00'14\"W · 580m skywalk"
            } else if (!sunsetUnlocked) {
                subtitle.text = "${5 - tapCount} more taps..."
            }
        }
    }

    private fun pulseRing(ring: View, delay: Long) {
        ring.animate().cancel()
        ring.scaleX = 0.8f
        ring.scaleY = 0.8f
        ring.alpha = 0.85f
        ring.animate()
            .scaleX(2.4f)
            .scaleY(2.4f)
            .alpha(0f)
            .setStartDelay(delay)
            .setDuration(750)
            .setInterpolator(DecelerateInterpolator())
            .start()
    }
}
