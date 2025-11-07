package com.example.manproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView

class ProfileFragment : Fragment() {

    data class MenuItem(
        val id: Int,
        val title: String,
        val description: String,
        val action: String,
        val hasToggle: Boolean = false,
        val defaultToggle: Boolean = false
    )

    private val userProfile = object {
        val name = "John Doe"
        val email = "john.doe@example.com"
        val phone = "+62 812-3456-7890"
        val address = "Jl. Gatot Subroto No. 123, Jakarta"
        val memberSince = "Jan 2024"
        val totalOrders = 5
        val completedOrders = 4
    }

    private val menuItems = listOf(
        MenuItem(1, "Personal Information", "Update your personal details", "edit-profile"),
        MenuItem(2, "Addresses", "Manage your saved addresses", "addresses"),
        MenuItem(3, "Notifications", "Manage notification preferences", "notifications", hasToggle = true, defaultToggle = true),
        MenuItem(4, "Privacy & Security", "Manage your privacy settings", "privacy"),
        MenuItem(5, "Help & Support", "Get help with your orders", "support")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageButton>(R.id.buttonBack)?.setOnClickListener {
            activity?.onBackPressedDispatcher?.onBackPressed()
        }

        // Header
        view.findViewById<TextView>(R.id.textName)?.text = userProfile.name
        view.findViewById<TextView>(R.id.textMemberSince)?.text = "Member since ${userProfile.memberSince}"
        view.findViewById<TextView>(R.id.textTotalOrders)?.text = userProfile.totalOrders.toString()
        view.findViewById<TextView>(R.id.textCompletedOrders)?.text = userProfile.completedOrders.toString()

        // Contact items
        bindContactItem(
            parent = view.findViewById(R.id.contactEmail),
            label = "Email",
            value = userProfile.email,
            iconRes = android.R.drawable.ic_dialog_email
        )
        bindContactItem(
            parent = view.findViewById(R.id.contactPhone),
            label = "Phone",
            value = userProfile.phone,
            iconRes = android.R.drawable.ic_menu_call
        )
        bindContactItem(
            parent = view.findViewById(R.id.contactAddress),
            label = "Address",
            value = userProfile.address,
            iconRes = android.R.drawable.ic_dialog_map
        )

        // Settings menu items
        val container: LinearLayout? = view.findViewById(R.id.containerMenuItems)
        container?.removeAllViews()
        menuItems.forEachIndexed { index, item ->
            val itemView = layoutInflater.inflate(R.layout.view_menu_item, container, false)
            itemView.findViewById<TextView>(R.id.textTitle).text = item.title
            itemView.findViewById<TextView>(R.id.textDescription).text = item.description
            itemView.findViewById<ImageView>(R.id.imageIcon).setImageResource(android.R.drawable.ic_menu_manage)

            val switchView = itemView.findViewById<Switch>(R.id.switchToggle)
            val chevronView = itemView.findViewById<ImageView>(R.id.imageChevron)
            if (item.hasToggle) {
                switchView.visibility = View.VISIBLE
                switchView.isChecked = item.defaultToggle
                chevronView.visibility = View.GONE
            } else {
                switchView.visibility = View.GONE
                chevronView.visibility = View.VISIBLE
            }

            // simple divider between items except last
            container?.let { parent ->
                parent.addView(itemView)
                if (index != menuItems.lastIndex) {
                    val divider = View(requireContext())
                    divider.layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        1
                    )
                    divider.setBackgroundColor(0xFFEEEEEE.toInt())
                    parent.addView(divider)
                }
            }
        }

        // Logout click (optional hook)
        view.findViewById<TextView>(R.id.textLogout)?.setOnClickListener {
            // Handle logout action
        }
    }

    private fun bindContactItem(parent: View?, label: String, value: String, iconRes: Int) {
        if (parent == null) return
        parent.findViewById<TextView>(R.id.textLabel)?.text = label
        parent.findViewById<TextView>(R.id.textValue)?.text = value
        parent.findViewById<ImageView>(R.id.imageIcon)?.setImageResource(iconRes)
    }
}