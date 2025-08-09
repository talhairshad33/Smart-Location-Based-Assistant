package com.earthmap.satellite.map.location.map.Utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class LocationBroadCastReceiver :BroadcastReceiver() {
    override fun onReceive(p0: Context?, p1: Intent?) {
        Toast.makeText(p0,"1233",Toast.LENGTH_SHORT).show()
    }
}