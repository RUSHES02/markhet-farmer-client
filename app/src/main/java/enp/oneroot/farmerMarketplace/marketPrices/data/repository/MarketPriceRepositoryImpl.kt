package enp.oneroot.farmerMarketplace.marketPrices.data.repository

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropName
import enp.oneroot.farmerMarketplace.marketPrices.data.remote.networking.MarketPricesDataSource
import enp.oneroot.farmerMarketplace.marketPrices.domain.MarketPriceRepository
import enp.oneroot.farmerMarketplace.marketPrices.domain.modals.Market

class MarketPriceRepositoryImpl (
	private val marketPricesDataSource: MarketPricesDataSource
): MarketPriceRepository {
	override suspend fun fetchMarkets(cropTypes: CropTypes): Result<List<Market>, NetworkError> {
		val response = marketPricesDataSource
			.fetchMarketPrices(
				crop = getCropName(cropTypes)
			)
		
		return response
	}
}