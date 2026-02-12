package br.com.fabfdev.myapplication.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import br.com.fabfdev.myapplication.databinding.ItemCatBinding

class CatRecyclerViewAdapter: RecyclerView.Adapter<CatRecyclerViewAdapter.ViewHolder>() {

    private val data = (1..20).map { it }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return ViewHolder(ItemCatBinding.inflate(inflater))
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        
    }

    override fun getItemCount(): Int {
        return data.size
    }

    class ViewHolder(binding: ItemCatBinding): RecyclerView.ViewHolder(binding.root) {}

}