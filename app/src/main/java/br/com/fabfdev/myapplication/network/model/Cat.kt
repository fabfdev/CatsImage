package br.com.fabfdev.myapplication.network.model

import kotlinx.serialization.Serializable

@Serializable
data class Cat(
    val id: String,
    val url: String,
)
