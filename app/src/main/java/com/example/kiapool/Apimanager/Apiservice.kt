package com.example.aminpool.Apimanager

import com.example.aminpool.Apimanager.datamodel.datachart
import com.example.aminpool.Apimanager.datamodel.newsdata
import com.example.aminpool.Apimanager.datamodel.rialclass
import com.example.aminpool.Apimanager.datamodel.topcoinsdata
import retrofit2.Call
import retrofit2.Callback
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Path
import retrofit2.http.Query

interface Apiservice {
    @Headers(API_KEY)
    @GET("v2/news/")
    fun getpopularnews(@Query("sortOrder") sortorder: String = "popular"): Call<newsdata>

    @Headers(API_KEY)
    @GET("top/totalvolfull")
    fun gettopcoins(
        @Query("ascending") sortorder: Boolean = true ,
        @Query("limit") limit_data: Int = 10,
        @Query("tsym") to_symbol: String = "USD",


    ): Call<topcoinsdata>

    @Headers(API_KEY)
    @GET("top/mktcapfull")
    fun gettopcoinsbasedmarketcap(
        @Query("limit") limit_data: Int = 10 ,
        @Query("tsym") to_symbol: String = "USD"

    ): Call<topcoinsdata>


    @Headers(API_KEY)
    @GET("v2/{period}")
    fun getdatachart(
        @Path("period") period :String ,
        @Query("fsym") fromSymbol :String ,
        @Query("limit") limit :Int ,
        @Query("aggregate")  aggregate:Int ,
        @Query("tsym") toSymbol :String = "USD"
    ):Call<datachart>


    @GET("latest/?api_key=free2dnf3eFoxIQoDR9c9vcINOTJHTdC")
    fun getrialprice():Call<rialclass>
}
