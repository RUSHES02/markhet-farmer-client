package com.example.markhetfarmerclient.home.domain

interface Paginator<Key, Item> {
	suspend fun loadNextItems()
	fun reset()
}