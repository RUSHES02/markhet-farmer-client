package enp.oneroot.farmerMarketplace.core.data.networking

import enp.oneroot.farmerMarketplace.BuildConfig

fun constructUrl(url: String): String {
	return when  {
		url.contains(BuildConfig.BASE_URL) -> url
		url.startsWith("/") -> BuildConfig.BASE_URL + url
		else -> BuildConfig.BASE_URL + "/" + url

	}
	return ""
}