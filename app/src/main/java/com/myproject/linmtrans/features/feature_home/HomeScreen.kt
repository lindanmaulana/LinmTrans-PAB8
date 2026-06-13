package com.myproject.linmtrans.features.feature_home

import android.Manifest
import android.text.Layout
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.myproject.linmtrans.data.DeparturePlace
import com.myproject.linmtrans.data.indonesiaTerminalList
import com.myproject.linmtrans.data.linmGarage
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

@Preview
@Composable
fun HomeScreen() {
    val listMenu = listOf("Semua", "Jateng", "Jabar", "Jatim", "Bali", "Sumatra")
    var activeMenu by remember { mutableStateOf("Semua") }
    val scrollState = rememberScrollState()

    var terminalTerpilih by remember { mutableStateOf<DeparturePlace?>(null) }

    if (terminalTerpilih != null) {
        PetaTerminalScreen(
            koordinatTerminal = terminalTerpilih!!.position,
            namaTerminal = terminalTerpilih!!.name,
            onBackClick = { terminalTerpilih = null }
        )
    } else {
        Scaffold() { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Beranda", style = MaterialTheme.typography.titleLarge)
                }

                LazyRow (
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(listMenu) { menu ->
                        val isSelected = (menu == activeMenu)

                        TextButton(
                            onClick = { activeMenu = menu },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSelected) Color(0xFF735BF2) else Color(0xFFEFEFEF),
                                contentColor = if (isSelected) Color.White else Color.DarkGray)
                        ) {
                            Text(text = menu)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Daftar Terminal Terdekat",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                )

                val listTerfilter = if (activeMenu == "Semua") {
                    indonesiaTerminalList
                } else {
                    indonesiaTerminalList.filter { it.id == activeMenu }
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(listTerfilter) { terminal ->
                        Card(
                            onClick = { terminalTerpilih = terminal },
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    modifier = Modifier.size(48.dp),
                                    shape = androidx.compose.foundation.shape.CircleShape,
                                    color = Color(0xFF735BF2).copy(alpha = 0.1f)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = androidx.compose.material.icons.Icons.Default.Place,
                                            contentDescription = "Ikon Terminal",
                                            tint = Color(0xFF735BF2),
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = terminal.name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = terminal.description,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            color = Color.Gray,
                                            fontSize = 14.sp,
                                            modifier = Modifier.weight(1f).padding(end = 8.dp)
                                        )

                                        Surface(
                                            shape = MaterialTheme.shapes.small,
                                            color = Color(0xFF735BF2).copy(alpha = 0.1f)
                                        ) {
                                            Text(
                                                text = terminal.id,
                                                color = Color(0xFF735BF2),
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetaTerminalScreen(
    koordinatTerminal: GeoPoint,
    namaTerminal: String,
    onBackClick: () -> Unit
) {
    var mapRef by remember { mutableStateOf<MapView?>(null) }
    var hasLocationPermission by remember { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        hasLocationPermission = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { context ->
                MapView(context).apply {
                    setTileSource(TileSourceFactory.MAPNIK)
                    setMultiTouchControls(true)
                    controller.setZoom(16.0)
                    controller.setCenter(koordinatTerminal)

                    val markerTerminal = Marker(this).apply {
                        position = koordinatTerminal
                        title = namaTerminal
                        subDescription = "Terminal Bus Aktif"
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                    }

                    val markerGarage = Marker(this).apply {
                        position = linmGarage
                        title = "Garasi LinmTrans"
                        subDescription = "Titik Pusat LinmTrans"
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                    }

                    val lokasiSayaOverlay =
                        MyLocationNewOverlay(GpsMyLocationProvider(context), this).apply {
                            enableMyLocation()
                        }

                    overlays.add(markerTerminal)
                    overlays.add(markerGarage)
                    overlays.add(lokasiSayaOverlay)

                    mapRef = this
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(16.dp)
                .align(Alignment.TopCenter),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A73E8))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Kembali",
                        tint = Color.White
                    )
                }
                Text(
                    text = "Lokasi: $namaTerminal",
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(24.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FloatingActionButton(
                onClick = {
                    val overlaySaya = mapRef?.overlays?.filterIsInstance<MyLocationNewOverlay>()?.firstOrNull()
                    overlaySaya?.enableMyLocation()

                    val myLocation = overlaySaya?.myLocation
                    if (myLocation != null) {
                        mapRef?.controller?.animateTo(myLocation)
                        mapRef?.controller?.setZoom(16.5)
                    } else {
                        overlaySaya?.enableFollowLocation()
                    }
                },
                containerColor = Color(0xFF1A73E8)
            ) {
                Icon(
                    imageVector = androidx.compose.material.icons.Icons.Default.Place,
                    contentDescription = "Ke Lokasi Saya",
                    tint = Color.White
                )
            }
                FloatingActionButton(
                    onClick = {
                        mapRef?.controller?.animateTo(linmGarage)
                        mapRef?.controller?.setZoom(16.5)
                    },
                    containerColor = Color(0xFF1A73E8)
                ) {
                    Icon(
                        imageVector = androidx.compose.material.icons.Icons.Default.Home,
                        contentDescription = "Ke Garasi",
                        tint = Color.White
                    )
                }

                FloatingActionButton(
                    onClick = {
                        mapRef?.controller?.animateTo(koordinatTerminal)
                        mapRef?.controller?.setZoom(16.5)
                    },
                    containerColor = Color(0xFF1A73E8)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Ke Terminal",
                        tint = Color.White
                    )
                }
            }
        }
    }