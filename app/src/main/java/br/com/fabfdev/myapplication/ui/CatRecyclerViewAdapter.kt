package br.com.fabfdev.myapplication.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import br.com.fabfdev.myapplication.databinding.ItemCatBinding
import br.com.fabfdev.myapplication.network.model.Cat
import br.com.fabfdev.myapplication.utils.getImageLoader
import coil3.load
import coil3.request.crossfade

class CatRecyclerViewAdapter : RecyclerView.Adapter<CatRecyclerViewAdapter.ViewHolder>() {

    private val data = mutableListOf<Cat>()

    fun setData(content: List<Cat>) {
        data.clear()
        data.addAll(content)
        println(content)
        notifyItemRangeInserted(0, content.size)
    }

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
        holder.bind(data[position])
    }

    override fun getItemCount(): Int {
        return data.size
    }

    class ViewHolder(private val binding: ItemCatBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Cat) {
            with(binding) {
                if (item.url.endsWith(".gif")) {
                    val imageLoader = binding.root.context.getImageLoader()
                    ivCat.load(item.url, imageLoader) { crossfade(true) }
                } else {
                    ivCat.load(item.url) { crossfade(true) }
                }
            }
        }
    }

}