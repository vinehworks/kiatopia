package com.example.aminpool.features.CoinActivity

import com.example.aminpool.Apimanager.datamodel.datachart
import com.robinhood.spark.SparkAdapter

class ChartAdapter(val histodata:List<datachart.Data.Data> , val baseline:Float): SparkAdapter() {
    override fun getCount(): Int {
        return histodata.size
    }

    override fun getItem(index: Int): datachart.Data.Data {
       return histodata[index]
    }

    override fun getY(index: Int): Float {
      return histodata[index].close.toFloat()
    }

    override fun hasBaseLine(): Boolean {
        return true
    }

    override fun getBaseLine(): Float {
        return baseline?.toFloat() ?: super.getBaseLine()
    }
}