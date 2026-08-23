package id.ac.polbeng.andri.aplikasi_uas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import id.ac.polbeng.andri.aplikasi_uas.databinding.ActivityDetailWisataBinding

class DetailWisataActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailWisataBinding

    companion object {
        const val EXTRA_WISATA = "extra_wisata"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailWisataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val wisata = intent.getSerializableExtra(EXTRA_WISATA) as Wisata?

        if (wisata != null) {
            supportActionBar?.title = wisata.nama
            binding.tvItemName.text = wisata.nama
            binding.tvItemLocation.text = wisata.lokasi
            binding.tvItemDetail.text = wisata.detail
            binding.ratingBar.rating = wisata.rating.toFloat()
            binding.tvItemRatingCount.text = getString(R.string.rating_format, wisata.ulasan)

            Glide.with(this)
                .load(wisata.gambar)
                .into(binding.imgItemPhoto)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}