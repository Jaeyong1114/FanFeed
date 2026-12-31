package com.jykim.fanfeed.domain.repository

import com.jykim.fanfeed.domain.model.Person

interface PersonRepository {
    suspend fun searchPeople(query: String): List<Person>
}