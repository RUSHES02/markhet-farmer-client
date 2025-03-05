package enp.oneroot.farmerMarketplace.marketPrices.domain

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.marketPrices.domain.modals.Market

interface MarketPriceRepository {
	suspend fun fetchMarkets(cropTypes: CropTypes): Result<List<Market>, NetworkError>
}