package id.ac.polbeng.andri.aplikasi_uas

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import id.ac.polbeng.andri.aplikasi_uas.databinding.ItemCardWisataBinding

class CardWisataAdapter(private val listWisata: ArrayList<Wisata>) :
    RecyclerView.Adapter<CardWisataAdapter.CardViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = ItemCardWisataBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind(listWisata[position])
    }

    override fun getItemCount(): Int = listWisata.size

    inner class CardViewHolder(private val binding: ItemCardWisataBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(wisata: Wisata) {
            with(binding) {
                Glide.with(itemView.context)
                    .load(wisata.gambar)
                    .apply(RequestOptions().override(350, 550))
                    .into(imgItemPhoto)
                tvItemName.text = wisata.nama
                tvItemDetail.text = wisata.detail
                btnSetDetail.setOnClickListener {
                    val intent = Intent(itemView.context, DetailWisataActivity::class.java)
                    intent.putExtra(DetailWisataActivity.EXTRA_WISATA, wisata)
                    itemView.context.startActivity(intent)
                }
            }
        }
    }
}