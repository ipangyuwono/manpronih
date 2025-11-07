package com.example.manproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HomeFragment : Fragment() {

    data class Service(val id: Int, val name: String)
    data class ActiveOrder(
        val id: String,
        val service: String,
        val status: String,
        val progress: Int,
        val estimatedTime: String
    )

    private val services = listOf(
        Service(1, "Premium Leather"),
        Service(2, "Fabric Cover"),
        Service(3, "Custom Design"),
        Service(4, "Quick Service")
    )

    private val activeOrders = listOf(
        ActiveOrder("ORD-001", "Premium Leather Installation", "In Progress", 65, "2 hours")
    )
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Header stats
        val stats = listOf(
            Pair("5", "Completed"),
            Pair("1", "Active"),
            Pair("4.8", "Rating")
        )
        val statsContainer = view.findViewById<LinearLayout>(R.id.containerStats)
        statsContainer?.removeAllViews()
        stats.forEachIndexed { index, (value, label) ->
            val statView = layoutInflater.inflate(R.layout.view_stat_card, statsContainer, false)
            statView.findViewById<TextView>(R.id.textStatValue).text = value
            statView.findViewById<TextView>(R.id.textStatLabel).text = label
            statsContainer?.addView(statView)
            if (index != stats.lastIndex) {
                val spacer = View(requireContext())
                spacer.layoutParams = LinearLayout.LayoutParams(12, LinearLayout.LayoutParams.MATCH_PARENT)
                statsContainer?.addView(spacer)
            }
        }

        // Active Orders
        val activeContainer = view.findViewById<LinearLayout>(R.id.containerActiveOrders)
        activeContainer?.removeAllViews()
        activeOrders.forEach { order ->
            val card = layoutInflater.inflate(R.layout.view_active_order_card, activeContainer, false)
            card.findViewById<TextView>(R.id.textOrderId).text = order.id
            card.findViewById<TextView>(R.id.textOrderService).text = order.service
            card.findViewById<TextView>(R.id.textOrderStatus).text = order.status
            card.findViewById<TextView>(R.id.textProgressPercent).text = "${order.progress}%"
            card.findViewById<ProgressBar>(R.id.progressActive).progress = order.progress
            card.findViewById<TextView>(R.id.textEta).text = "Est. ${order.estimatedTime} remaining"
            activeContainer?.addView(card)
        }

        // Services (2 columns grid via rows of two)
        val servicesContainer = view.findViewById<LinearLayout>(R.id.containerServices)
        servicesContainer?.removeAllViews()
        var i = 0
        while (i < services.size) {
            val row = LinearLayout(requireContext())
            row.orientation = LinearLayout.HORIZONTAL
            row.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            val left = layoutInflater.inflate(R.layout.view_service_card, row, false)
            left.findViewById<TextView>(R.id.textServiceName).text = services[i].name
            row.addView(left)

            if (i + 1 < services.size) {
                val right = layoutInflater.inflate(R.layout.view_service_card, row, false)
                right.findViewById<TextView>(R.id.textServiceName).text = services[i + 1].name
                row.addView(right)
            } else {
                val spacer = View(requireContext())
                spacer.layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
                row.addView(spacer)
            }

            servicesContainer?.addView(row)

            val gap = View(requireContext())
            gap.layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 12)
            servicesContainer?.addView(gap)

            i += 2
        }

        view.findViewById<Button>(R.id.buttonOrderNew)?.setOnClickListener {
            // Navigate to order screen
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment HomeFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            HomeFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}