package com.example.myapplication.presentation.ui

import android.Manifest
import android.bluetooth.BluetoothDevice
import android.content.Context
import androidx.lifecycle.ViewModel

import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.BleRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BleViewModel(
    private val context: Context,
    private val repository: BleRepository = BleRepository(context)
) : ViewModel() {
    val devices: StateFlow<List<BluetoothDevice>> = repository.devices
    val isScanning: StateFlow<Boolean> = repository.isScanning

    fun startScan() = viewModelScope.launch {
        repository.startScan()
    }

    fun stopScan() = viewModelScope.launch {
        repository.stopScan()
    }

    override fun onCleared() {
        repository.stopScan()
        super.onCleared()
    }
}
