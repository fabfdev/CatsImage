package br.com.fabfdev.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fabfdev.myapplication.network.KtorHttpClient
import br.com.fabfdev.myapplication.network.model.Cat
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CatViewModel: ViewModel() {

    private val _catsStateFlow = MutableStateFlow<CatState>(CatState.CatLoading)
    val catsStateFlow: StateFlow<CatState> = _catsStateFlow.asStateFlow()

    fun loadCats() {
        viewModelScope.launch {
            _catsStateFlow.emit(CatState.CatLoading)
            val result = KtorHttpClient.getAllCats()
            result.onSuccess { res ->
                _catsStateFlow.emit(CatState.CatSuccess(res))
            }.onFailure { e ->
                e.printStackTrace()
                _catsStateFlow.emit(CatState.CatError)
            }
        }
    }

}

sealed class CatState {
    object CatLoading: CatState()
    data class CatSuccess(val data: List<Cat>): CatState()
    object CatError: CatState()
}