package com.example.aminpool.Apimanager.datamodel

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class cOINaboutdataITEM (
        var coinWebsite :String? = "no-data" ,
        var coinGithub :String? = "no-data" ,
        var coinTwitter :String? = "no-data" ,
        var coinDesc :String? = "no-data" ,
        var coinReddit :String? = "no-data"
    ) : Parcelable
