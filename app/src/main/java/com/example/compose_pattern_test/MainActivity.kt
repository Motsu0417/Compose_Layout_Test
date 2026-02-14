package com.example.compose_pattern_test

import android.graphics.drawable.Drawable
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose_pattern_test.ui.theme.Compose_Pattern_TestTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Compose_Pattern_TestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding),
                        onClick = { doNothing() }
                    )
                }
            }
        }
    }

    private fun doNothing(){
        // doNothing
        Log.d("DEBUGGING", "doNothing()")
    }
}

data class Artist(val name: String, val lastPosted: String, val avatarId:Int, val imageId: Int )

val artist = Artist(
    "Alfred Sisley",
    "3 minutes ago",
    R.drawable.alfred_sisley,
    R.drawable.picture_01,
    )

val iconImageModifier = Modifier
    .size(48.dp)
    .padding(4.dp)
    .clip(CircleShape)

@Composable
fun ArtistCard(){
    Text(text = "Alfred Sisley")
    Text(text = "3 minutes ago", fontSize = 14.sp)
}

@Composable
fun ArtistCardColumn(){
    Column(
        modifier = Modifier.padding(4.dp)
    ){
        Text(
            text = "Alfred Sisley",
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "3 minutes ago",
            fontSize = 12.sp,
            color = Color.Gray
            )
    }
}

@Composable
fun ArtistAvatar(artist: Artist){
    Box(
        modifier = Modifier.padding(end = 4.dp)
    ){
        Image(
            painter = painterResource(artist.avatarId),
            contentDescription = "Artist Image",
            contentScale = ContentScale.Crop,
            modifier = iconImageModifier
        )
        Icon(
            Icons.Filled.CheckCircle,
            contentDescription = "Check Icon",
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(22.dp)
                .padding(3.dp)
                .background(Color.White, CircleShape)
            )
    }
}

@Composable
fun ArtistCardRow(artist: Artist) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        ArtistAvatar(artist)
        Column {
            Text(text = artist.name, fontWeight = FontWeight.Bold)
            Text(text = artist.lastPosted, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun ArtistCardArrangement(artist: Artist) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.End
    ) {
        ArtistAvatar(artist)
        Column {
            Text(text = artist.name, fontWeight = FontWeight.Bold)
            Text(text = artist.lastPosted, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun SearchResult(){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.End
    ) {
        ArtistAvatar(artist)
        Column {
            Text(text = artist.name, fontWeight = FontWeight.Bold)
            Text(text = artist.lastPosted, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun ArtistCardModifiers(
    artist: Artist,
    onClick: () -> Unit,
    modifier: Modifier
){
    val padding = 16.dp
    Column(
        Modifier
            .clickable(onClick = onClick)
            .padding(padding)
            .fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            ArtistAvatar(artist)
            Column {
                Text(text = artist.name, fontWeight = FontWeight.Bold)
                Text(text = artist.lastPosted, fontSize = 12.sp, color = Color.Gray)
            }
        }
        Spacer(Modifier.size(padding))
        Card(
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Image(
                painter = painterResource(artist.imageId),
                contentDescription = "Artist Image"
            )
        }
    }
}

@Composable
fun WithConstraintComposable(){
    BoxWithConstraints {
        Text("My minHeight is $minHeight while my maxWidth is $maxWidth")
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(name: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    BackHandler(
        enabled = drawerState.isOpen
    ) {
        scope.launch { drawerState.close() }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier
                    .width(200.dp) // ここでお好みの幅を指定
                    .fillMaxHeight()
                ) {
                Text("メニュー", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("ホーム") },
                    selected = true,
                    onClick = { /* 画面遷移など */ },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("設定") },
                    selected = false,
                    onClick = { /* 設定へ */ },
                    icon = { Icon(Icons.Default.Settings, contentDescription = null) }
                )
            }
        }) {
        Scaffold(
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(200,20,60),
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White,
                        actionIconContentColor = Color.White
                    ),
                    title = { Text(stringResource(R.string.app_name)) },
                    navigationIcon = {
                        IconButton(onClick = {
                            // ドロワーを開く処理（実際にはscope.launch { drawerState.open() }が必要）
                            scope.launch {
                                drawerState.open()
                            }
                            Log.d("MainActivity", "MainScreen: drawerOpen")
                        }) {
                            Icon(Icons.Outlined.Menu, contentDescription = "メニューを開く")
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = modifier.padding(innerPadding)
            ) {
                ArtistCardModifiers(artist, onClick, modifier)
            }
        }
    }
}
@Preview(showBackground = true)
@Preview(showBackground = true, locale = "ja")
@Composable
fun Preview(){
    Compose_Pattern_TestTheme() {
        MainScreen("Android", onClick ={})
    }

}