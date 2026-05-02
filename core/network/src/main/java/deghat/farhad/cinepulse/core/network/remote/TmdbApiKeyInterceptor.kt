package deghat.farhad.cinepulse.core.network.remote

import java.io.IOException
import okhttp3.Interceptor
import okhttp3.Response

class TmdbApiKeyInterceptor(
    private val apiKey: String
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        if (apiKey.isBlank()) {
            throw IOException("TMDB API key is missing. Add tmdb.api.key to local.properties.")
        }

        val authenticatedUrl = chain.request()
            .url
            .newBuilder()
            .addQueryParameter("api_key", apiKey)
            .build()

        val authenticatedRequest = chain.request()
            .newBuilder()
            .url(authenticatedUrl)
            .build()

        return chain.proceed(authenticatedRequest)
    }
}
