package com.example.kiapool.features.CoinActivity

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aminpool.Apimanager.ALL
import com.example.aminpool.Apimanager.Apimanager
import com.example.aminpool.Apimanager.BASE_URL_TWITTER
import com.example.aminpool.Apimanager.HOUR
import com.example.aminpool.Apimanager.HOURS24
import com.example.aminpool.Apimanager.MONTH
import com.example.aminpool.Apimanager.MONTH3
import com.example.aminpool.Apimanager.WEEK
import com.example.aminpool.Apimanager.YEAR
import com.example.aminpool.Apimanager.datamodel.cOINaboutdataITEM
import com.example.aminpool.Apimanager.datamodel.datachart
import com.example.aminpool.Apimanager.datamodel.topcoinsdata
import com.example.aminpool.features.CoinActivity.ChartAdapter
import com.example.kiapool.R
import com.example.kiapool.databinding.ActivityCoinBinding

class CoinActivity : AppCompatActivity() {
    lateinit var binding: ActivityCoinBinding
    lateinit var  dataThisCoin:topcoinsdata.Data
    lateinit var  dataThisCoinAbout:cOINaboutdataITEM
    val apimanager = Apimanager()
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        binding= ActivityCoinBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        val fromintent = intent.getBundleExtra("datatosendtocoinactivity")


        dataThisCoin = fromintent!!.getParcelable("bundel1")!!

        if (fromintent.getParcelable<cOINaboutdataITEM>("bundel2") != null) {
            dataThisCoinAbout = fromintent.getParcelable<cOINaboutdataITEM>("bundel2")!!
        } else {
            dataThisCoinAbout = cOINaboutdataITEM()
        }


        binding.layoutToolbar.toolbar.title = dataThisCoin.coinInfo.name
        initui()
    }


    private fun initui() {
        initchartui()
        initstaticticsui()
        initaboutui()
    }

    private fun initaboutui() {
        binding.layoutAbout.txtWebsite.text = dataThisCoinAbout.coinWebsite
        binding.layoutAbout.txtGithub.text = dataThisCoinAbout.coinGithub
        binding.layoutAbout.txtReddit.text = dataThisCoinAbout.coinReddit
        binding.layoutAbout.txtTwitter.text = "@" + dataThisCoinAbout.coinTwitter
        binding.layoutAbout.txtAboutCoin.text = dataThisCoinAbout.coinDesc

        binding.layoutAbout.txtWebsite.setOnClickListener {
            if(dataThisCoinAbout.coinWebsite != "no-data"){
                openWebsiteDataCoin(dataThisCoinAbout.coinWebsite!!)
            }
            else{
                openWebsiteDataCoin("https://www.livecoinwatch.com/")
            }

        }
        binding.layoutAbout.txtGithub.setOnClickListener {
            if(dataThisCoinAbout.coinGithub!="no-data"){
                openWebsiteDataCoin(dataThisCoinAbout.coinGithub!!)
            }
            else{
                openWebsiteDataCoin("https://www.livecoinwatch.com/")
            }
        }
        binding.layoutAbout.txtReddit.setOnClickListener {
            if(dataThisCoinAbout.coinReddit.equals("no-data") ){
                openWebsiteDataCoin(dataThisCoinAbout.coinReddit!!)
            }
            else{
                openWebsiteDataCoin("https://www.livecoinwatch.com/")
            }

        }
        binding.layoutAbout.txtTwitter.setOnClickListener {
            if(dataThisCoinAbout.coinTwitter != "no-data"){
                openWebsiteDataCoin(BASE_URL_TWITTER + dataThisCoinAbout.coinTwitter!!)
            }
            else{
                openWebsiteDataCoin("https://www.livecoinwatch.com/")
            }

        }


    }

    private fun openWebsiteDataCoin(String:String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(String))
        startActivity(intent)
    }


    private fun initstaticticsui() {

        binding.layoutStatistics.tvOpenAmount.text = dataThisCoin.dISPLAY.uSD.oPEN24HOUR
        binding.layoutStatistics.tvTodaysHighAmount.text = dataThisCoin.dISPLAY.uSD.hIGH24HOUR
        binding.layoutStatistics.tvTodayLowAmount.text = dataThisCoin.dISPLAY.uSD.lOW24HOUR
        binding.layoutStatistics.tvChangeTodayAmount.text = dataThisCoin.dISPLAY.uSD.cHANGE24HOUR
        binding.layoutStatistics.tvAlgorithm.text = dataThisCoin.coinInfo.algorithm
        binding.layoutStatistics.tvTotalVolume.text = dataThisCoin.dISPLAY.uSD.tOTALVOLUME24H
        binding.layoutStatistics.tvAvgMarketCapAmount.text = dataThisCoin.dISPLAY.uSD.mKTCAP
        binding.layoutStatistics.tvSupplyNumber.text = dataThisCoin.dISPLAY.uSD.sUPPLY
    }

    @SuppressLint("SetTextI18n")
    private fun initchartui() {
        var period = HOUR
        getandshowdatatochart(period)
        binding.layoutChart.radioGroupMain.setOnCheckedChangeListener { group, checkedId ->
            when(checkedId){
                R.id.radio_12h -> period = HOUR
                R.id.radio_1d -> period = HOURS24
                R.id.radio_1m -> period = MONTH
                R.id.radio_1w -> period = WEEK
                R.id.radio_1y -> period = YEAR
                R.id.radio_3m-> period = MONTH3
                R.id.radio_all -> period = ALL

            }
            getandshowdatatochart(period)
        }
        binding.layoutChart.txtChartPrice.text = dataThisCoin.dISPLAY.uSD.pRICE.toString()
        binding.layoutChart.txtChartChange2.text = dataThisCoin.dISPLAY.uSD.cHANGEPCT24HOUR + "%"
        binding.layoutChart.txtChartChange1.text = dataThisCoin.dISPLAY.uSD.cHANGE24HOUR
        val taghir = dataThisCoin.rAW.uSD.cHANGE24HOUR
        if (taghir>0){
            binding.layoutChart.txtChartChange2.setTextColor(ContextCompat.getColor(binding.root.context, R.color.colorGain))
            binding.layoutChart.txtChartUpdown.setTextColor(ContextCompat.getColor(binding.root.context, R.color.colorGain))
            binding.layoutChart.txtChartUpdown.text ="🔼"
            binding.layoutChart.sparkviewMain.lineColor = (ContextCompat.getColor(binding.root.context, R.color.colorGain))
        }
        else if (taghir< 0){
            binding.layoutChart.txtChartChange2.setTextColor(ContextCompat.getColor(binding.root.context, R.color.colorLoss))
            binding.layoutChart.txtChartUpdown.setTextColor(ContextCompat.getColor(binding.root.context, R.color.colorLoss))
            binding.layoutChart.txtChartUpdown.text = "🔽"
            binding.layoutChart.sparkviewMain.lineColor = (ContextCompat.getColor(binding.root.context, R.color.colorLoss))
        }
        else{
            binding.layoutChart.txtChartChange2.text = "0"
        }
        binding.layoutChart.sparkviewMain.setScrubListener {
            if (it == null){
                binding.layoutChart.txtChartPrice.text = dataThisCoin.dISPLAY.uSD.pRICE.toString()
            }
            else{
                binding.layoutChart.txtChartPrice.text ="$ " + ( it as datachart.Data.Data).close.toString()
            }
        }
    }

    private fun getandshowdatatochart(period:String) {
        apimanager.getdatachart(dataThisCoin.coinInfo.name , period, object :Apimanager.API_CALLBACK<Pair<List<datachart.Data.Data> , datachart.Data.Data?>>{
            override fun succsesdata(data: Pair<List<datachart.Data.Data>, datachart.Data.Data?>) {
                val chartAdapter = ChartAdapter(data.first , data.second?.close!!.toFloat())
                binding.layoutChart.sparkviewMain.adapter = chartAdapter
            }

            override fun erordata(Eror: String) {
                Toast.makeText(this@CoinActivity, Eror, Toast.LENGTH_SHORT).show()
            }

        })

    }

}
