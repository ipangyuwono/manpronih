package com.example.manproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView

class   TrackingFragment : Fragment() {

    data class TimelineItem(
        val title: String,
        val time: String,
        val description: String,
        val subStatus: String? = null
    )

    private val headerData = object {
        val orderId = "ORD-001"
        val title = "Premium Leather Installation"
        val progress = 65
        val currentStep = "Installation in Progress"
        val eta = "Est. Remaining 2 hours"
    }

    private val timeline = listOf(
        TimelineItem("Order Confirmed", "09:00 AM", "Your order has been confirmed"),
        TimelineItem("Material Preparation", "10:00 AM", "Preparing materials for installation"),
        TimelineItem("Installation in Progress", "11:50 AM", "Installing your new seat covers", "Currently processing..."),
        TimelineItem("Quality Check", "02:00 PM", "Final inspection and quality assurance"),
        TimelineItem("Ready for Pickup", "03:00 PM", "Your vehicle is ready"),
        TimelineItem("Estimated Completion", "Nov 2, 2025 03:00 PM", "")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_tracking, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Header binding
        view.findViewById<TextView>(R.id.textOrderId)?.text = headerData.orderId
        view.findViewById<TextView>(R.id.textOrderTitle)?.text = headerData.title
        view.findViewById<ProgressBar>(R.id.progressOverall)?.progress = headerData.progress
        view.findViewById<TextView>(R.id.textOverallProgress)?.text = "Overall Progress"
        view.findViewById<TextView>(R.id.textCurrentStep)?.text = headerData.currentStep
        view.findViewById<TextView>(R.id.textEta)?.text = headerData.eta
        view.findViewById<TextView>(R.id.textEstimatedCompletion)?.text = "${headerData.eta.replace("Est. Remaining ", "")}" // placeholder if footer bound elsewhere

        // Timeline list
        val container: LinearLayout? = view.findViewById(R.id.containerTimeline)
        container?.removeAllViews()
        timeline.forEachIndexed { index, item ->
            val itemView = layoutInflater.inflate(R.layout.view_timeline_item, container, false)
            itemView.findViewById<TextView>(R.id.textTitle).text = item.title
            itemView.findViewById<TextView>(R.id.textTime).text = item.time
            itemView.findViewById<TextView>(R.id.textDescription).text = item.description
            val sub = itemView.findViewById<TextView>(R.id.textSubStatus)
            if (item.subStatus.isNullOrBlank()) {
                sub.visibility = View.GONE
            } else {
                sub.visibility = View.VISIBLE
                sub.text = item.subStatus
            }

            container?.let { parent ->
                parent.addView(itemView)
                if (index != timeline.lastIndex) {
                    val spacer = View(requireContext())
                    spacer.layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        12
                    )
                    parent.addView(spacer)
                }
            }
        }
    }
}