package es.etg.pmdm.map.ud2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import es.etg.pmdm.map.ud2.databinding.ItemMythBinding


class MythAdapter( private val myths: List<Myth>,
                   private val onPulse:(Myth) -> Unit): RecyclerView.Adapter<MythAdapter.MythViewHolder>() {
    class MythViewHolder(val binding: ItemMythBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MythViewHolder {
        val binding = ItemMythBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return MythViewHolder(binding)
    }
    override fun onBindViewHolder(holder: MythViewHolder,position: Int){
        val myth = myths[position]
        holder.binding.tvName.text = myth.name
        holder.binding.tvLocation.text = myth.location
        holder.binding.root.setOnClickListener{onPulse(myth)}
    }

    override fun getItemCount()=myths.size
}