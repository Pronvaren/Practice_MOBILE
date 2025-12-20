package com.example.practice_mobile.data.service

import okhttp3.OkHttpClient
import java.net.InetSocketAddress
import java.net.Proxy

object HttpClient {
    private const val PROXY_HOST = "10.207.106.77"
    private const val PROXY_PORT = 3128

    private const val USE_PROXY = false

    val client: OkHttpClient by lazy {
        val builder = OkHttpClient.Builder()

        if (USE_PROXY) {
            val proxy = Proxy(
                Proxy.Type.HTTP,
                InetSocketAddress(PROXY_HOST, PROXY_PORT)
            )
            builder.proxy(proxy)
        }

        builder.build()
    }
}