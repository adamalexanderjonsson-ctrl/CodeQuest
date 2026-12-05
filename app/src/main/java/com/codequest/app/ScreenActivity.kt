package com.codequest.app

import android.os.Bundle
import android.graphics.Typeface
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

// Shared layout and interface helpers.
abstract class ScreenActivity : AppCompatActivity() {

    protected lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_screen)
        content = findViewById(R.id.content)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.screen)
        ) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or
                    WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(
                bars.left, bars.top, bars.right, bars.bottom
            )
            insets
        }
    }

    protected fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    protected fun label(
        value: String,
        size: Float = 16f,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            if (bold) setTypeface(typeface, Typeface.BOLD)
            setPadding(0, dp(8), 0, dp(12))
            content.addView(this)
        }
    }

    protected fun button(
        value: String,
        action: () -> Unit
    ): MaterialButton {
        return MaterialButton(this).apply {
            text = value
            isAllCaps = false
            minimumHeight = dp(48)
            setOnClickListener { action() }
            layoutParams = LinearLayout.LayoutParams(
                -1, -2
            ).apply {
                bottomMargin = dp(8)
            }
            content.addView(this)
        }
    }
}
