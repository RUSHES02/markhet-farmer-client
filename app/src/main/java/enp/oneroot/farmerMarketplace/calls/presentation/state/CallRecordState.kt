package enp.oneroot.farmerMarketplace.calls.presentation.state

import enp.oneroot.farmerMarketplace.calls.domain.modal.Call

data class CallRecordState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val calls: List<Call> = emptyList(),
	val isLoading: Boolean = false,
	val error: String? = null,
	val endReached: Boolean = false,
	val page: Int = 1
)
