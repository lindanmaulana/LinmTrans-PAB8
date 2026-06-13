package com.myproject.linmtrans

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.myproject.linmtrans.data.indonesiaTerminalList
import com.myproject.linmtrans.data.linmGarage
import com.myproject.linmtrans.navigation.AppNavigation
import com.myproject.linmtrans.ui.theme.LinmTransTheme
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        Configuration.getInstance().load(applicationContext, getSharedPreferences("osm_prefs", Context.MODE_PRIVATE))
        Configuration.getInstance().userAgentValue = packageName

        setContent {
            LinmTransTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OpenStreetMap() {
    var isSatelitMode by remember { mutableStateOf(false) }
    var showDropdown by remember { mutableStateOf(false) }
    var mapRef by remember { mutableStateOf<MapView?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { context ->
                MapView(context).apply {
                    setTileSource(TileSourceFactory.MAPNIK)
                    setMultiTouchControls(true)
                    controller.setZoom(16.5)
                    controller.setCenter(linmGarage)

                    indonesiaTerminalList.forEach { location ->
                        val marker = Marker(this).apply {
                            position = location.position
                            title = location.name
                            subDescription = location.description
                            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        }

                        overlays.add(marker)
                    }

                    mapRef = this
                }
            },

            modifier = Modifier.fillMaxSize(),
            update = { view ->
                if (isSatelitMode) {
                    view.setTileSource(TileSourceFactory.OpenTopo)
                } else {
                    view.setTileSource(TileSourceFactory.MAPNIK)
                }

                mapRef = view
            }
        )

        FloatingActionButton(
            onClick = {
                mapRef?.controller?.animateTo(linmGarage)
                mapRef?.controller?.setZoom(16.5)
            },
            modifier = Modifier.align(Alignment.BottomEnd).padding(24.dp),
            containerColor = Color(0xFF1A73E8)
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Ke Garasi",
                tint = Color.White
            )
        }
    }
}