package com.example.kiapool.features.Marketactivity

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aminpool.Apimanager.Apimanager
import com.example.aminpool.Apimanager.datamodel.Coinaboutdata
import com.example.aminpool.Apimanager.datamodel.cOINaboutdataITEM
import com.example.aminpool.Apimanager.datamodel.rialclass
import com.example.aminpool.Apimanager.datamodel.topcoinsdata
import com.example.aminpool.features.Marketactivity.RecyclerMarketAdapter
import com.example.aminpool.features.Marketactivity.clicki
import com.example.kiapool.R
import com.example.kiapool.databinding.ActivityMarketBinding
import com.example.kiapool.databinding.DialogrialBinding
import com.example.kiapool.features.CoinActivity.CoinActivity
import com.google.gson.Gson

class MarketActivity : AppCompatActivity() , clicki {
    lateinit var binding: ActivityMarketBinding
    lateinit var datanews: ArrayList<Pair<String, String>>
    var sortboolean = true
    var coinnumber = 10
    val apimanager = Apimanager()
    lateinit var aboutdatamap: MutableMap<String, cOINaboutdataITEM>
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMarketBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        getdatafromassets()
        binding.layoutToolbar.toolbar.title = "Market"

        binding.layoutWatchlist.btnShowMore.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.livecoinwatch.com/"))
            startActivity(intent)
        }
        binding.swipeRefreshMain.setOnRefreshListener {
            inui()
            Handler(Looper.getMainLooper()).postDelayed({
                binding.swipeRefreshMain.isRefreshing = false

            }, 1000)
        }
        binding.change.textinputsort.editText!!.addTextChangedListener{
            if(it.toString().equals("marketcap"))
            {
                getcoinsfromnetbasedmarketcap()
            }
            if(it.toString().equals("price")){
                sortboolean = true
                getcoinsfromnet()
            }
            true
        }
        binding.change.edtcoins.addTextChangedListener {
            if (it.toString() == ""){
                coinnumber = 10
                getcoinsfromnet()
            }
            else{
                if(it.toString().toInt() in 0..100){
                    coinnumber = it.toString().toInt()
                    getcoinsfromnet()
                }
            }


        }

    }

    override fun onResume() {
        super.onResume()
        inui()
    }

    private fun inui() {
        sorting()
        getnewsfromnet()
        getcoinsfromnet()

    }

    private fun sorting() {
        val sort = listOf("marketcap" , "price" )
        val adapter = ArrayAdapter(this , R.layout.sortview , R.id.txtsort , sort)
        ( binding.change.textinputsort.editText as AutoCompleteTextView).setAdapter(adapter)
    }

    private fun getdatafromassets() {
        val fileinString = applicationContext.assets.open("currencyinfo.json").bufferedReader()
            .use { it.readText() }
        aboutdatamap = mutableMapOf()
        val gson = Gson()
        val coinaboutdata = gson.fromJson(fileinString, Coinaboutdata::class.java)
        coinaboutdata.forEach {
            aboutdatamap[it.currencyName] = cOINaboutdataITEM(
                it.info.web,
                it.info.github,
                it.info.twt,
                it.info.desc,
                it.info.reddit
            )


        }

    }
    private fun getnewsfromnet() {
        apimanager.getnews(object : Apimanager.API_CALLBACK<ArrayList<Pair<String, String>>> {
            override fun succsesdata(data: ArrayList<Pair<String, String>>) {
                datanews = data
                refreshNews()
            }

            override fun erordata(Eror: String) {
                Toast.makeText(this@MarketActivity, Eror, Toast.LENGTH_SHORT).show()
            }

        })
    }
    private fun refreshNews() {
        val randomnews = (0..49).random()
        binding.layoutNews.txtnews.text = datanews[randomnews].first
        binding.layoutNews.imgnews.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(datanews[randomnews].second))
            startActivity(intent)
        }
        binding.layoutNews.txtnews.setOnClickListener {
            refreshNews()
        }
    }
    private fun getcoinsfromnet() {
        apimanager.gettopcoinnews(sortboolean , coinnumber,object : Apimanager.API_CALLBACK<List<topcoinsdata.Data>> {
            override fun succsesdata(data: List<topcoinsdata.Data>) {
                showdatainrecyclerview(data)
            }

            override fun erordata(Eror: String) {
                Toast.makeText(this@MarketActivity, Eror, Toast.LENGTH_SHORT).show()
            }

        })
    }
    private fun getcoinsfromnetbasedmarketcap() {
        apimanager.gettopcoinnewsbasedmarket(coinnumber , object : Apimanager.API_CALLBACK<List<topcoinsdata.Data>> {
            override fun succsesdata(data: List<topcoinsdata.Data>) {
                showdatainrecyclerview(data)
            }

            override fun erordata(Eror: String) {
                Toast.makeText(this@MarketActivity, Eror, Toast.LENGTH_SHORT).show()
            }

        })
    }
    private fun showdatainrecyclerview(data: List<topcoinsdata.Data>) {
        val recycleradapter = RecyclerMarketAdapter(ArrayList(data), this)
        binding.layoutWatchlist.recyclerMain.adapter = recycleradapter
        binding.layoutWatchlist.recyclerMain.layoutManager =
            LinearLayoutManager(this, RecyclerView.VERTICAL, false)

    }
    @SuppressLint("SuspiciousIndentation")
    override fun oncoinitemclick(datacoin: topcoinsdata.Data) {
        //agar data ha emkan null dashtand be jay intent baiad maghadir ra dar bundel berizim
        val intent = Intent(this, CoinActivity::class.java)
        val bundel = Bundle()
        bundel.putParcelable("bundel1", datacoin)
        bundel.putParcelable("bundel2", aboutdatamap[datacoin.coinInfo.name])

        intent.putExtra("datatosendtocoinactivity", bundel)
        startActivity(intent)
    }
    override fun coinwebpage(intent: Intent) {
        startActivity(intent)
    }
    override fun onlongclicked(datacoin: topcoinsdata.Data) {
        apimanager.getrial(object : Apimanager.API_CALLBACK<rialclass.HaratNaghdiBuy> {
            override fun succsesdata(data:rialclass.HaratNaghdiBuy) {
                val dialogrial = AlertDialog.Builder(this@MarketActivity).create()
                val dialogview = DialogrialBinding.inflate(layoutInflater)
                dialogrial.setView(dialogview.root)
                val tomandollor = data.value.toFloat()
                val priceperdolor = datacoin.rAW.uSD.pRICE.toString()
                val taghribi = priceperdolor.substring(0 , priceperdolor.indexOf('.')+2).toFloat()

                dialogview.textView5.text = data.value
                dialogview.textViewrial.text = " تومن " + (tomandollor * taghribi).toString()
                dialogrial.show()
            }

            override fun erordata(Eror: String) {
                val dialogrial = AlertDialog.Builder(this@MarketActivity).create()
                val dialogview = DialogrialBinding.inflate(layoutInflater)
                dialogrial.setView(dialogview.root)
                val tomandollor = (50000).toFloat()
                val price = datacoin.rAW.uSD.pRICE.toString().toFloat()
                dialogview.textView5.text = "50000"
                dialogview.textViewrial.text =Eror
                dialogrial.show()

            }

        })

    }

}