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
import com.example.wow.databinding.ActivityMusicPageBinding

class MusicPage : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMusicPageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMusicPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val appmus: ImageButton = findViewById(R.id.appmus)

        val url = "https://music.apple.com/profile/m0chi_07"

            appmus.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                startActivity(intent)
            }
        val spotify: ImageButton = findViewById(R.id.spot)

        val url1 = "https://open.spotify.com/user/31x44lutu5qmh2rx7nioxkby44wy?si=5e24c9761c1340bb"

        spotify.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url1))
            startActivity(intent)
        }
        val bandlab: ImageButton = findViewById(R.id.band)

        val url2 = "https://www.bandlab.com/deguzman_2003"

        bandlab.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url2))
            startActivity(intent)
        }
        try {
            val animation = AnimationUtils.loadAnimation(this, R.anim.hand_animation)
            val controller = LayoutAnimationController(animation)

            val linearLayout = findViewById<LinearLayout>(R.id.music_page)
            linearLayout.layoutAnimation = controller
            linearLayout.startLayoutAnimation()
        } catch (e: Exception) {
            Log.e("ThirdPageActivity", "Error applying animation: ${e.message}")
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_music_page)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }
}