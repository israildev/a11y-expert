package dev.a11yexpert.sample.views

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import dev.a11yexpert.sample.databinding.ActivityOrdersBinding
import dev.a11yexpert.sample.databinding.ItemOrderBinding

data class Order(val id: Int, val title: String, val date: String, val price: String, val delivered: Boolean)

class OrdersActivity : AppCompatActivity() {

    private val orders = mutableListOf(
        Order(1, "Order #1042", "12 Nov 2026", "$59", delivered = true),
        Order(2, "Order #1043", "18 Nov 2026", "$24", delivered = false),
        Order(3, "Order #1044", "25 Nov 2026", "$112", delivered = true),
        Order(4, "Order #1045", "02 Dec 2026", "$9", delivered = false),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityOrdersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener { finish() }

        val adapter = OrdersAdapter(orders)
        binding.list.layoutManager = LinearLayoutManager(this)
        binding.list.adapter = adapter

        ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            override fun onMove(
                rv: RecyclerView,
                vh: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ) = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.bindingAdapterPosition
                orders.removeAt(position)
                adapter.notifyItemRemoved(position)
                Toast.makeText(this@OrdersActivity, "Order cancelled", Toast.LENGTH_SHORT).show()
            }
        }).attachToRecyclerView(binding.list)
    }
}

private class OrdersAdapter(private val items: List<Order>) :
    RecyclerView.Adapter<OrdersAdapter.Holder>() {

    class Holder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        Holder(ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val order = items[position]
        val context = holder.itemView.context
        with(holder.binding) {
            title.text = order.title
            date.text = order.date
            price.text = order.price
            status.setColorFilter(if (order.delivered) Color.parseColor("#43A047") else Color.parseColor("#FB8C00"))

            title.setOnClickListener {
                Toast.makeText(context, "Open ${order.title}", Toast.LENGTH_SHORT).show()
            }
            more.setOnClickListener {
                Toast.makeText(context, "More options", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
