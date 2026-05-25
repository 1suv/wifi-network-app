package com.suv.wifi

import android.net.wifi.ScanResult
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NetworkItem(result: ScanResult) {
    Card(modifier = Modifier.padding(vertical = 6.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = result.SSID.ifEmpty { "<hidden>" }, style = MaterialTheme.typography.titleMedium)
            Text(text = "BSSID: ${result.BSSID}")
            Text(text = "Signal: ${result.level} dBm")
            Text(text = "Frequency: ${result.frequency} MHz")
            Text(text = "Security: ${result.capabilities}")
        }
    }
}
