package com.example.wow

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.animation.AnimationUtils
import android.view.animation.LayoutAnimationController
import android.widget.ImageButton
import android.widget.LinearLayout
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.wow.databinding.ActivitySocPageBinding

class SocPage : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivitySocPageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySocPageBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val fb: ImageButton = findViewById(R.id.fb)

        val url = "https://web.facebook.com/MiguelDgzmn"

        fb.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
        val insta: ImageButton = findViewById(R.id.insta)

        val url1 = "https://www.instagram.com/deguzman_2003/"

        insta.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url1))
            startActivity(intent)
        }
        val x: ImageButton = findViewById(R.id.x)

        val url2 = "https://x.com/deguzman_2003"

        x.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url2))
            startActivity(intent)
        }
        try {
            val animation = AnimationUtils.loadAnimation(this, R.anim.hand_animation)
            val controller = LayoutAnimationController(animation)

            val linearLayout = findViewById<LinearLayout>(R.id.soc)
            linearLayout.layoutAnimation = controller
            linearLayout.startLayoutAnimation()
        } catch (e: Exception) {
            Log.e("ThirdPageActivity", "Error applying animation: ${e.message}")
        }

    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_soc_page)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }
}