package com.example.wow

import android.content.Intent
import com.example.wow.ui.customviews.TypingAnimationTextView
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import com.example.wow.databinding.ActivityFirstpageBinding

class FirstPage : AppCompatActivity() {
    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityFirstpageBinding
    private var isAnimationComplete = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFirstpageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val animatedText2 = findViewById<TypingAnimationTextView>(R.id.animated_text2)

        animatedText2.visibility = View.INVISIBLE

        binding.root.setOnClickListener {
            if (!isAnimationComplete) {
                animatedText2.visibility = View.VISIBLE
                animatedText2.startAnimation()
                isAnimationComplete = true // Set to true after animation starts
            } else {
                val intent = Intent(this, SecondPage::class.java)
                startActivity(intent)
            }
        }

        // Add a listener to TypingAnimationTextView to detect animation completion
        animatedText2.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (s.toString() == animatedText2.fullText) {
                    // Animation is complete, allow navigation to SecondPage
                    isAnimationComplete = true
                }
            }
        })
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_firstpage)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }
}