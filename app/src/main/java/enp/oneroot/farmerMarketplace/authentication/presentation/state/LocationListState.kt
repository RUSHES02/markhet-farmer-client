package enp.oneroot.farmerMarketplace.authentication.presentation.state


data class LocationListState (
    val loading: Boolean = false,
    val success: Boolean = false,
    val data: List<String> = emptyList(),
)