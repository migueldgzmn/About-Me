package com.example.wow

import android.os.Bundle
import android.util.Log
import android.view.animation.AnimationUtils
import android.view.animation.LayoutAnimationController
import android.widget.LinearLayout
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.wow.databinding.ActivityFamPageBinding

class FamPage : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityFamPageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFamPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        try {
            val animation = AnimationUtils.loadAnimation(this, R.anim.hand_animation)
            val controller = LayoutAnimationController(animation)

            val linearLayout = findViewById<LinearLayout>(R.id.fam_page)
            linearLayout.layoutAnimation = controller
            linearLayout.startLayoutAnimation()
        } catch (e: Exception) {
            Log.e("ThirdPageActivity", "Error applying animation: ${e.message}")
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_fam_page)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }
}