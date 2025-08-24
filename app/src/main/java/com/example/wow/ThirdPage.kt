package com.example.wow

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.animation.AnimationUtils
import android.view.animation.LayoutAnimationController
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.wow.databinding.ActivityThirdpageBinding

class ThirdPage : AppCompatActivity() {

    private lateinit var binding: ActivityThirdpageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityThirdpageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val btnClick: ImageButton = findViewById(R.id.hob_but)
        btnClick.setOnClickListener {
            val intent = Intent(this, HobPage::class.java)
            startActivity(intent)
        }

        val btnClick1: ImageButton = findViewById(R.id.mus_but)
        btnClick1.setOnClickListener {
            val intent = Intent(this, MusicPage::class.java)
            startActivity(intent)
        }
        val btnClick2: ImageButton = findViewById(R.id.fam_but)
        btnClick2.setOnClickListener {
            val intent = Intent(this, FamPage::class.java)
            startActivity(intent)
        }
        val btnClick3: ImageButton = findViewById(R.id.sociallss)
        btnClick3.setOnClickListener {
            val intent = Intent(this, SocPage::class.java)
            startActivity(intent)
        }

        try {
            val animation = AnimationUtils.loadAnimation(this, R.anim.hand_animation)
            val controller = LayoutAnimationController(animation)

            val linearLayout = findViewById<LinearLayout>(R.id.thirdpage_linear_layout)
            linearLayout.layoutAnimation = controller
            linearLayout.startLayoutAnimation()
        } catch (e: Exception) {
            Log.e("ThirdPageActivity", "Error applying animation: ${e.message}")
        }
    }
}