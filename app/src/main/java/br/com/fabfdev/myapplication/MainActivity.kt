package br.com.fabfdev.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import br.com.fabfdev.myapplication.databinding.ActivityMainBinding
import br.com.fabfdev.myapplication.ui.CatRecyclerViewAdapter
import br.com.fabfdev.myapplication.ui.MarginItemDecorator
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: CatViewModel by viewModels()

    private val catAdapter = CatRecyclerViewAdapter()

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
        setupObservables()
    }

    override fun onResume() {
        super.onResume()

        viewModel.loadCats()
    }

    private fun setupViews() {
        setupRecyclerView()
    }

    private fun setupObservables() {
        lifecycleScope.launch {
            viewModel.catsStateFlow.collectLatest { catState ->
                when(catState) {
                    is CatState.CatLoading -> binding.showContentLoading()
                    is CatState.CatSuccess -> {
                        binding.showContentSuccess()
                        catAdapter.setData(catState.data)
                    }
                    is CatState.CatError -> binding.showContentError()
                }
            }
        }
    }

    private fun setupRecyclerView() {
        val spacingInPixels = resources.getDimensionPixelSize(R.dimen.item_spacing)
        with(binding.lSuccess.rvCats) {
            adapter = catAdapter
            addItemDecoration(MarginItemDecorator(spacingInPixels))
        }
    }

    private fun ActivityMainBinding.showContentLoading() {
        progressBar.isVisible = true
        lSuccess.root.isVisible = false
        lError.root.isVisible = false
    }

    private fun ActivityMainBinding.showContentSuccess() {
        progressBar.isVisible = false
        lSuccess.root.isVisible = true
        lError.root.isVisible = false
    }

    private fun ActivityMainBinding.showContentError() {
        progressBar.isVisible = false
        lSuccess.root.isVisible = false
        lError.root.isVisible = true
    }

}