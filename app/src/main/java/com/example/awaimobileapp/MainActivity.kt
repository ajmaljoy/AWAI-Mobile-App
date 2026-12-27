package com.example.awaimobileapp

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.example.awaimobileapp.databinding.ActivityMainBinding
import com.example.awaimobileapp.ui.home.HomeFragment
import com.example.awaimobileapp.ui.people.PeopleFragment
import com.example.awaimobileapp.ui.profile.ProfileFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime()
            )
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        binding.bottomNav.setOnItemSelectedListener { item -> showTab(item.itemId) }

        supportFragmentManager.addOnBackStackChangedListener { updateNavVisibility() }

        if (savedInstanceState == null) {
            binding.bottomNav.menu.findItem(R.id.nav_home).isChecked = true
            showTab(R.id.nav_home)
        } else {
            applyTabColors(binding.bottomNav.selectedItemId)
        }
        updateNavVisibility()
    }

    private fun showTab(itemId: Int): Boolean {
        val fragment: Fragment = when (itemId) {
            R.id.nav_home -> HomeFragment()
            R.id.nav_people -> PeopleFragment()
            R.id.nav_profile -> ProfileFragment()
            else -> return false
        }
        applyTabColors(itemId)
        supportFragmentManager.commit {
            replace(R.id.fragmentContainer, fragment)
        }
        return true
    }

    private fun updateNavVisibility() {
        binding.bottomNav.visibility =
            if (supportFragmentManager.backStackEntryCount > 0) View.GONE else View.VISIBLE
    }

    private fun applyTabColors(itemId: Int) {
        val backgroundRes: Int
        val activeRes: Int
        val inactiveRes: Int
        when (itemId) {
            R.id.nav_people -> {
                backgroundRes = R.color.people_pink
                activeRes = R.color.people_text_dark
                inactiveRes = R.color.people_nav_inactive
            }
            R.id.nav_profile -> {
                backgroundRes = R.color.profile_bg
                activeRes = R.color.profile_nav_active
                inactiveRes = R.color.profile_nav_inactive
            }
            else -> {
                backgroundRes = R.color.awai_blue
                activeRes = R.color.white
                inactiveRes = R.color.nav_inactive
            }
        }
        val tint = ColorStateList(
            arrayOf(intArrayOf(android.R.attr.state_checked), intArrayOf()),
            intArrayOf(
                ContextCompat.getColor(this, activeRes),
                ContextCompat.getColor(this, inactiveRes)
            )
        )
        binding.main.setBackgroundColor(ContextCompat.getColor(this, backgroundRes))
        binding.bottomNav.itemIconTintList = tint
        binding.bottomNav.itemTextColor = tint
    }
}