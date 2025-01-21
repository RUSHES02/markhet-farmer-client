package enp.oneroot.farmerMarketplace.home.domain

interface Paginator<Key, Item> {
	suspend fun loadNextItems()
	fun reset()
}