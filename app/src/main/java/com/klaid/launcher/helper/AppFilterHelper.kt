package com.klaid.launcher.helper

import com.klaid.launcher.data.AppModel

interface AppFilterHelper {
    fun onAppFiltered(items:List<AppModel>)
}