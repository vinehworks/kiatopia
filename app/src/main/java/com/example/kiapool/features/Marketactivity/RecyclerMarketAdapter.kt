package com.example.aminpool.features.Marketactivity

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.aminpool.Apimanager.BASE_URL_IMAGE
import com.example.aminpool.Apimanager.datamodel.topcoinsdata
import com.example.kiapool.R
import com.example.kiapool.databinding.ItemRecyclerMarketBinding


class RecyclerMarketAdapter(val data: ArrayList<topcoinsdata.Data> , val clicki: clicki) :
    RecyclerView.Adapter<RecyclerMarketAdapter.MarketRecyclerViewHolder>() {
    lateinit var binding: ItemRecyclerMarketBinding

    inner class MarketRecyclerViewHolder(itemview: View) : RecyclerView.ViewHolder(itemview) {
        @SuppressLint("SetTextI18n")
        fun binder(data: topcoinsdata.Data) {
            binding.txtCoinName.text = data.coinInfo.fullName
            binding.txtPrice.text = data.dISPLAY.uSD.pRICE
            val marketcap = data.rAW.uSD.mKTCAP/1000000000
            val indxof = marketcap.toString().indexOf('.')
            binding.txtMarketCap.text ="$" + marketcap.toString().substring(0 , indxof ) + " B"
            val taghir = data.rAW.uSD.cHANGE24HOUR
            if (taghir>0){
                binding.txtTaghir.text = data.rAW.uSD.cHANGEPCT24HOUR.toString().substring(0 , 4) + "%"
                binding.txtTaghir.setTextColor(ContextCompat.getColor(binding.root.context, R.color.colorGain))

            }
            else if (taghir< 0){
                binding.txtTaghir.text = data.rAW.uSD.cHANGEPCT24HOUR.toString().substring(0 , 5) + "%"
                binding.txtTaghir.setTextColor(ContextCompat.getColor(binding.root.context, R.color.colorLoss))

            }
            else{
                binding.txtTaghir.text = "0"
            }

            Glide
                .with(itemView)
                .load(BASE_URL_IMAGE + data.coinInfo.imageUrl)
                .into(binding.imgItem)
            itemView.setOnClickListener {
                clicki.oncoinitemclick(data)
            }
            binding.imgItem.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW , Uri.parse(BASE_URL_IMAGE + data.coinInfo.url))
                clicki.coinwebpage(intent)
            }
            itemView.setOnLongClickListener {
                clicki.onlongclicked(data)
                true
            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MarketRecyclerViewHolder {
        binding =
            ItemRecyclerMarketBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MarketRecyclerViewHolder(binding.root)
    }

    override fun onBindViewHolder(holder: MarketRecyclerViewHolder, position: Int) {
        holder.binder(data[position])
    }

    override fun getItemCount(): Int {
        return data.size
    }
}
interface clicki{
    fun oncoinitemclick(datacoin: topcoinsdata.Data)
    fun coinwebpage(intent: Intent)
    fun onlongclicked(datacoin: topcoinsdata.Data)
}