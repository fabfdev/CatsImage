package br.com.fabfdev.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.fabfdev.myapplication.databinding.ActivityMainBinding
import br.com.fabfdev.myapplication.ui.CatRecyclerViewAdapter
import br.com.fabfdev.myapplication.ui.MarginItemDecorator

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupViews()
    }

    private fun setupViews() {
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val spacingInPixels = resources.getDimensionPixelSize(R.dimen.item_spacing)
        with(binding.lSuccess.rvCats) {
            adapter = CatRecyclerViewAdapter()
            addItemDecoration(MarginItemDecorator(spacingInPixels))
        }
    }

}