package com.example.aminpool.Apimanager.datamodel


import com.google.gson.annotations.SerializedName
data class rialclass(
    @SerializedName("harat_naghdi_buy")
    val haratNaghdiBuy: HaratNaghdiBuy,
    @SerializedName("harat_naghdi_sell")
    val haratNaghdiSell: HaratNaghdiSell,
    @SerializedName("dolar_harat_sell")
    val dolarHaratSell: DolarHaratSell
) {
    data class HaratNaghdiBuy(
        @SerializedName("change")
        val change: Int,
        @SerializedName("date")
        val date: String,
        @SerializedName("timestamp")
        val timestamp: Int,
        @SerializedName("value")
        val value: String
    )

    data class HaratNaghdiSell(
        @SerializedName("change")
        val change: Int,
        @SerializedName("date")
        val date: String,
        @SerializedName("timestamp")
        val timestamp: Int,
        @SerializedName("value")
        val value: String
    )

    data class DolarHaratSell(
        @SerializedName("change")
        val change: Int,
        @SerializedName("date")
        val date: String,
        @SerializedName("timestamp")
        val timestamp: Int,
        @SerializedName("value")
        val value: String
    )
}