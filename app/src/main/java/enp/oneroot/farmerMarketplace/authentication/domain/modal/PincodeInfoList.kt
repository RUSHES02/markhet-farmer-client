package enp.oneroot.farmerMarketplace.authentication.domain.modal

data class PincodeInfoList(
	val message: String,
	val data: List<PincodeInfo>,
	val status: String
)
