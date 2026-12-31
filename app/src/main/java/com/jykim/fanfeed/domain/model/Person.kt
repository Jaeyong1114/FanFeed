package com.jykim.fanfeed.domain.model

data class Person(
    val id: String,
    val name: String,
    val imageUrl: String? = null,
    val description: String? = null,
)