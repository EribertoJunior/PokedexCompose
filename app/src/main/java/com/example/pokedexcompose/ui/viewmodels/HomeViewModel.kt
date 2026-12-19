package com.example.pokedexcompose.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.pokedexcompose.domain.usecase.GetPokemonListUseCase
import com.example.pokedexcompose.ui.mappers.toUI
import com.example.pokedexcompose.ui.models.PokemonUI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HomeViewModel(getPokemonListUseCase: GetPokemonListUseCase) : ViewModel() {

    val uiState: Flow<PagingData<PokemonUI>> = getPokemonListUseCase()
        .map { pagingData -> pagingData.map { it.toUI() } }
        .cachedIn(viewModelScope)
}
