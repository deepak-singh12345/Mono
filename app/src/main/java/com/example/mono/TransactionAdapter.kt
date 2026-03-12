package com.example.mono

import android.animation.LayoutTransition
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TransactionAdapter(
    private val transactionList: List<Transaction>
) : RecyclerView.Adapter<TransactionAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val transaction = transactionList[position]

        holder.name.text = transaction.name
        holder.date.text = transaction.date
        holder.amount.text = transaction.amount
        holder.icon.setImageResource(transaction.icon)

        if(transaction.isIncome) {
            holder.amount.setTextColor(Color.parseColor("#2ECC71"))
        } else {
            holder.amount.setTextColor(Color.parseColor("#E74C3C"))
        }
    }

    override fun getItemCount(): Int {
        return transactionList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.appIcon)
        val name: TextView = itemView.findViewById(R.id.appName)
        val date: TextView = itemView.findViewById(R.id.date)
        val amount: TextView = itemView.findViewById(R.id.amount)
    }


}