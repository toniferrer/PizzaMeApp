package com.toniferrer.pizzameapp

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf

class LifecycleViewModel : ViewModel() {
    val eventList = mutableStateListOf<String>()

    fun addEvent(event: String) {
        eventList.add(event)
    }

    fun clearEvents() {
        eventList.clear()
    }
}