package com.example.wow

import android.os.Bundle
import android.util.Log
import android.view.animation.AnimationUtils
import android.view.animation.LayoutAnimationController
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import com.example.wow.databinding.ActivityHobPageBinding

class HobPage : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityHobPageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHobPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        try {
            val animation = AnimationUtils.loadAnimation(this, R.anim.hand_animation)
            val controller = LayoutAnimationController(animation)

            val linearLayout = findViewById<LinearLayout>(R.id.hob_page)
            linearLayout.layoutAnimation = controller
            linearLayout.startLayoutAnimation()
        } catch (e: Exception) {
            Log.e("ThirdPageActivity", "Error applying animation: ${e.message}")
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_hob_page)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }
}