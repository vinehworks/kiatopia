package com.example.aminpool.Apimanager

import android.util.Log
import com.example.aminpool.Apimanager.datamodel.*
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.concurrent.thread


class Apimanager {
    private val apiservice:Apiservice
    private val apiservicerial:Apiservice
    init {
 val retrofit = Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(GsonConverterFactory.create()).build()
        apiservice = retrofit.create(Apiservice::class.java)
        val retrofitrial = Retrofit.Builder().baseUrl(BASE_RIAL).addConverterFactory(GsonConverterFactory.create()).build()
        apiservicerial = retrofitrial.create(Apiservice::class.java)

    }

    fun getnews(apicallback:API_CALLBACK<ArrayList<Pair<String , String>>>){
        apiservice.getpopularnews().enqueue(object :Callback<newsdata>{
            override fun onResponse(call: Call<newsdata>, response: Response<newsdata>) {
                val data = response.body()!!
                val datasend :ArrayList<Pair<String , String>> = arrayListOf()
                data.data.forEach {
                    datasend.add(Pair(it.title , it.url))
                }
               apicallback.succsesdata(datasend)
            }

            override fun onFailure(call: Call<newsdata>, t: Throwable) {
             apicallback.erordata(t.toString())
            }

        })
    }
    fun gettopcoinnews(sort:Boolean , limit:Int ,  apicallback:API_CALLBACK<List<topcoinsdata.Data>>){
        apiservice.gettopcoins(sort , limit).enqueue(object :Callback<topcoinsdata>{
            override fun onResponse(call: Call<topcoinsdata>, response: Response<topcoinsdata>) {
                val data = response.body()
                apicallback.succsesdata(data!!.data)
                Log.v("okkkk " ,"ok")
            }

            override fun onFailure(call: Call<topcoinsdata>, t: Throwable) {
                apicallback.erordata(t.message.toString())
                Log.v("fucked up " , t.toString())
            }

        })


    }
    fun gettopcoinnewsbasedmarket(limit: Int ,apicallback:API_CALLBACK<List<topcoinsdata.Data>>){
        apiservice.gettopcoinsbasedmarketcap(limit).enqueue(object :Callback<topcoinsdata>{
            override fun onResponse(call: Call<topcoinsdata>, response: Response<topcoinsdata>) {
                val data = response.body()
                apicallback.succsesdata(data!!.data)
                Log.v("okkkk " ,"ok")
            }

            override fun onFailure(call: Call<topcoinsdata>, t: Throwable) {
                apicallback.erordata(t.message.toString())
                Log.v("fucked up " , t.toString())
            }

        })

    }
    fun getdatachart(symbole:String , period:String  , apicallback: API_CALLBACK<Pair<List<datachart.Data.Data> , datachart.Data.Data?>>) {
        var histoperiod = HOUR
        var limit = 30
        var aggr = 1
        when (period) {
            HOUR -> {
                histoperiod = HISTO_MINUTE
                limit = 60
                aggr = 12
            }
            HOURS24 -> {
                histoperiod = HISTO_HOUR
                limit = 24
            }
            MONTH -> {
                histoperiod = HISTO_DAY
                limit = 30
            }
            MONTH3 -> {
                histoperiod = HISTO_DAY
                limit = 90
            }
            WEEK -> {
                histoperiod = HISTO_HOUR
                aggr = 6
            }
            YEAR -> {
                histoperiod = HISTO_DAY
                aggr = 13
            }
            ALL -> {
                histoperiod = HISTO_DAY
                aggr = 30
                limit = 2000
            }

        }
        apiservice.getdatachart(histoperiod, symbole, limit, aggr)
            .enqueue(object : Callback<datachart> {


                override fun onResponse(call: Call<datachart>, response: Response<datachart>) {

                    val data1 = response.body()!!.data.data
                    val data2 = response.body()!!.data.data.maxByOrNull {
                        it.close.toFloat()
                    }

                    apicallback.succsesdata(Pair(data1, data2))
                }

                override fun onFailure(call: Call<datachart>, t: Throwable) {
                    apicallback.erordata(t.toString())
                }

            })
    }
        fun getrial(apicallback:API_CALLBACK<rialclass.HaratNaghdiBuy>){
            apiservicerial.getrialprice().enqueue(object :Callback<rialclass>{
                override fun onResponse(call: Call<rialclass>, response: Response<rialclass>) {
                    val data = response.body()
                    apicallback.succsesdata(data?.haratNaghdiBuy!!)

                }

                override fun onFailure(call: Call<rialclass>, t: Throwable) {
                  apicallback.erordata(t.toString())
                }

            })

        }


    interface API_CALLBACK<T>{
        fun succsesdata(data:T)
        fun erordata(Eror:String)
    }
}