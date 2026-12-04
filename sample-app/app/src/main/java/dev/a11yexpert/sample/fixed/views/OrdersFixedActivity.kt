package dev.a11yexpert.sample.fixed.views

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import dev.a11yexpert.sample.R
import dev.a11yexpert.sample.databinding.ActivityOrdersFixedBinding
import dev.a11yexpert.sample.databinding.ItemOrderFixedBinding
import dev.a11yexpert.sample.views.Order

class OrdersFixedActivity : AppCompatActivity() {

    private val orders = mutableListOf(
        Order(1, "Order #1042", "12 Nov 2026", "$59", delivered = true),
        Order(2, "Order #1043", "18 Nov 2026", "$24", delivered = false),
        Order(3, "Order #1044", "25 Nov 2026", "$112", delivered = true),
        Order(4, "Order #1045", "02 Dec 2026", "$9", delivered = false),
    )
    private lateinit var adapter: OrdersFixedAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityOrdersFixedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setAccessibilityHeading(binding.title, true)
        binding.back.setOnClickListener { finish() }

        adapter = OrdersFixedAdapter(orders, ::cancelOrder)
        binding.list.layoutManager = LinearLayoutManager(this)
        binding.list.adapter = adapter

        // Swipe stays for touch users; TalkBack users get the same "Cancel order" action on each item.
        ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            override fun onMove(
                rv: RecyclerView,
                vh: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ) = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                cancelOrder(orders[viewHolder.bindingAdapterPosition])
            }
        }).attachToRecyclerView(binding.list)
    }

    private fun cancelOrder(order: Order) {
        val position = orders.indexOf(order)
        if (position < 0) return
        orders.removeAt(position)
        adapter.notifyItemRemoved(position)
        Toast.makeText(this, getString(R.string.fx_order_cancelled, order.title), Toast.LENGTH_SHORT).show()
    }
}

private class OrdersFixedAdapter(
    private val items: List<Order>,
    private val onCancel: (Order) -> Unit,
) : RecyclerView.Adapter<OrdersFixedAdapter.Holder>() {

    class Holder(val binding: ItemOrderFixedBinding) : RecyclerView.ViewHolder(binding.root) {
        val actionIds = mutableListOf<Int>()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        Holder(ItemOrderFixedBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val order = items[position]
        val context = holder.itemView.context
        with(holder.binding) {
            title.text = order.title
            date.text = order.date
            price.text = order.price
            status.setText(if (order.delivered) R.string.fx_delivered else R.string.fx_in_transit)
            statusDot.imageTintList = ColorStateList.valueOf(
                if (order.delivered) Color.parseColor("#43A047") else Color.parseColor("#FB8C00")
            )

            itemRoot.setOnClickListener {
                Toast.makeText(context, order.title, Toast.LENGTH_SHORT).show()
            }
            more.contentDescription = context.getString(R.string.fx_more_options, order.title)
            more.setOnClickListener {
                Toast.makeText(context, more.contentDescription, Toast.LENGTH_SHORT).show()
            }

            // Views are recycled: remove actions from the previous bind before adding new ones.
            holder.actionIds.forEach { ViewCompat.removeAccessibilityAction(itemRoot, it) }
            holder.actionIds.clear()
            ViewCompat.replaceAccessibilityAction(
                itemRoot, AccessibilityActionCompat.ACTION_CLICK,
                context.getString(R.string.fx_open_details), null
            )
            holder.actionIds += ViewCompat.addAccessibilityAction(
                itemRoot, context.getString(R.string.fx_cancel_order)
            ) { _, _ -> onCancel(order); true }
        }
    }
}
