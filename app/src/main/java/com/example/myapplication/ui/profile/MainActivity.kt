package com.example.myapplication.ui.profile

import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import com.bumptech.glide.Glide
import com.example.myapplication.R
import com.example.myapplication.data.model.User

class MainActivity : AppCompatActivity() {

    private val viewModel: UserProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel.loadProfile()

        viewModel.user.observe(this) { user ->
            bindUser(user)
        }

        viewModel.error.observe(this) {
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        }
    }

    private fun bindUser(user: User) {

        // Avatar
        Glide.with(this)
            .load(user.avatar)
            .circleCrop()
            .into(findViewById(R.id.imgAvatar))

        // Texts
        findViewById<TextView>(R.id.tvName).text = user.name
        findViewById<TextView>(R.id.tvUsername).text = user.username
        findViewById<TextView>(R.id.tvLocation).text =
            "${user.location.city}, ${user.location.country}"

        findViewById<TextView>(R.id.tvFollowers).text =
            "${user.statistics.followers} Followers"

        findViewById<TextView>(R.id.tvFollowing).text =
            "${user.statistics.following} Following"

        // Social Icons
        findViewById<ImageView>(R.id.iconWebsite).setOnClickListener {
            openLink(user.social.website)
        }

        findViewById<ImageView>(R.id.iconInstagram).setOnClickListener {
            openLink(user.social.profiles.first { it.platform == "Instagram" }.url)
        }

        findViewById<ImageView>(R.id.iconFacebook).setOnClickListener {
            openLink(user.social.profiles.first { it.platform == "Facebook" }.url)
        }
    }

    private fun openLink(url: String) {
        val intent = CustomTabsIntent.Builder().build()
        intent.launchUrl(this, Uri.parse(url))
    }
}

