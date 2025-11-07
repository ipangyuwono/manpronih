package com.example.manproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import java.text.NumberFormat
import java.util.Locale

class OrdersFragment : Fragment() {

    data class Order(
        val id: String,
        val service: String,
        val date: String,
        val status: String,
        val price: Int,
        val paymentMethod: String,
        val progress: Int
    )

    private val allOrders = listOf(
        Order("ORD-001", "Premium Leather Installation", "Nov 2, 2025", "In Progress", 2_500_000, "QRIS", 65),
        Order("ORD-002", "Sports Racing Design", "Oct 28, 2025", "Completed", 3_500_000, "Cash", 100),
        Order("ORD-003", "Fabric Cover Standard", "Oct 15, 2025", "Completed", 1_800_000, "QRIS", 100),
        Order("ORD-004", "Custom Design Premium", "Sep 20, 2025", "Completed", 4_200_000, "QRIS", 100),
    )

    private var currentFilter = "all"
    private var currentQuery = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_orders, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.buttonBack)?.setOnClickListener {
            activity?.onBackPressedDispatcher?.onBackPressed()
        }

        view.findViewById<EditText>(R.id.inputSearch)?.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentQuery = s?.toString() ?: ""
                renderOrders(view)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        setupFilters(view)
        renderOrders(view)
    }

    private fun setupFilters(root: View) {
        val container = root.findViewById<LinearLayout>(R.id.containerFilters)
        container?.removeAllViews()
        val filters = listOf("all", "in progress", "completed")
        filters.forEach { filter ->
            val chip = LayoutInflater.from(requireContext()).inflate(R.layout.view_filter_chip, container, false) as TextView
            chip.text = filter.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
            styleFilterChip(chip, isActive = currentFilter == filter)
            chip.setOnClickListener {
                currentFilter = filter
                // refresh chips
                setupFilters(root)
                renderOrders(root)
            }
            container?.addView(chip)
        }
    }

    private fun styleFilterChip(chip: TextView, isActive: Boolean) {
        if (isActive) {
            chip.setBackgroundResource(R.drawable.bg_chip_active)
            chip.setTextColor(0xFFFFFFFF.toInt())
        } else {
            chip.setBackgroundResource(R.drawable.bg_chip_outline)
            chip.setTextColor(0xFF2D336B.toInt())
        }
    }

    private fun renderOrders(root: View) {
        val listContainer = root.findViewById<LinearLayout>(R.id.containerOrders)
        val empty = root.findViewById<View>(R.id.emptyState)
        val orders = allOrders.filter { order ->
            val matchesQuery = order.id.contains(currentQuery, true) || order.service.contains(currentQuery, true)
            val matchesFilter = currentFilter == "all" || order.status.equals(currentFilter, true)
            matchesQuery && matchesFilter
        }
        listContainer?.removeAllViews()
        if (orders.isEmpty()) {
            empty?.visibility = View.VISIBLE
            return
        } else {
            empty?.visibility = View.GONE
        }

        val currency = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
        orders.forEachIndexed { index, order ->
            val itemView = layoutInflater.inflate(R.layout.view_order_card, listContainer, false)
            itemView.findViewById<TextView>(R.id.textOrderId).text = order.id
            itemView.findViewById<TextView>(R.id.textService).text = order.service
            itemView.findViewById<TextView>(R.id.textDate).text = order.date

            val status = itemView.findViewById<TextView>(R.id.textStatus)
            status.text = order.status
            if (order.status.equals("In Progress", true)) {
                status.setTextColor(0xFF2563EB.toInt())
                status.setBackgroundColor(0xFFDBEAFE.toInt())
            } else {
                status.setTextColor(0xFF16A34A.toInt())
                status.setBackgroundColor(0xFFD1FAE5.toInt())
            }

            val progressContainer = itemView.findViewById<View>(R.id.containerProgress)
            val progressText = itemView.findViewById<TextView>(R.id.textProgressPercent)
            val progressBar = itemView.findViewById<android.widget.ProgressBar>(R.id.progressBar)
            if (order.status.equals("In Progress", true)) {
                progressContainer.visibility = View.VISIBLE
                progressText.text = "${order.progress}%"
                progressBar.progress = order.progress
            } else {
                progressContainer.visibility = View.GONE
            }

            itemView.findViewById<TextView>(R.id.textPaymentMethod).text = order.paymentMethod
            itemView.findViewById<TextView>(R.id.textPrice).text = currency.format(order.price).replace("Rp", "Rp ")

            itemView.setOnClickListener {
                // Navigate to tracking screen (hook to your nav)
            }

            listContainer?.addView(itemView)
            if (index != orders.lastIndex) {
                val spacer = View(requireContext())
                spacer.layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 12)
                listContainer?.addView(spacer)
            }
        }
    }
}