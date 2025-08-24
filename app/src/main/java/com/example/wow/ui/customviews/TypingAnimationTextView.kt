package com.example.wow.ui.customviews

import android.content.Context
import android.graphics.Color
import android.os.Handler
import android.os.Looper
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView

class TypingAnimationTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : AppCompatTextView(context, attrs, defStyleAttr) {

    private var index = 0
    private val handler = Handler(Looper.getMainLooper())
    private var isAnimating = false
    val fullText = "Hello\nWorld >"


    private val runnable = object : Runnable {
        override fun run() {
            append(fullText[index].toString())
            index++
            if (index < fullText.length) {
                handler.postDelayed(this, 50)
            } else {
                isAnimating = false
                applyColorSpans()
            }
        }
    }

    private fun applyColorSpans() {
        val spannable = SpannableString(fullText)
        val worldStartIndex = fullText.indexOf("World >")
        if (worldStartIndex != -1) {
            spannable.setSpan(
                ForegroundColorSpan(Color.WHITE),
                worldStartIndex,
                worldStartIndex + "World >".length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            setText(spannable) // Update the text using setText()
        }
    }

    fun startAnimation() {
        if (!isAnimating) {
            isAnimating = true
            index = 0
            setText("")
            handler.postDelayed(runnable, 50)
        }
    }
}
