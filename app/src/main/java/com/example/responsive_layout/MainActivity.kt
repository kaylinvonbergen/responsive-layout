package com.example.responsive_layout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { ResponsiveLayoutScreen() } }
    }
}

@Composable
fun ResponsiveLayoutScreen() {
    val options = remember { List(8) { "Option ${it + 1}" } }
    var selected by rememberSaveable { mutableIntStateOf(0) }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 16.dp, start = 8.dp, end = 8.dp, bottom = 8.dp)
            .navigationBarsPadding()
    ) {
        val isWide = this.maxWidth >= 600.dp

        if (!isWide) {
            // phone layout
            Column(Modifier.fillMaxSize()) {
                OptionsList(
                    options = options,
                    selected = selected,
                    onSelect = { selected = it },
                    modifier = Modifier.weight(1f)
                )
                DetailPane(
                    title = options[selected],
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )
            }
        } else {
            // tablet or landscape mode
            Row(Modifier.fillMaxSize()) {
                OptionsList(
                    options = options,
                    selected = selected,
                    onSelect = { selected = it },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )

                Spacer(Modifier.width(8.dp))

                DetailPane(
                    title = options[selected],
                    modifier = Modifier
                        .weight(2f)
                        .fillMaxHeight()
                )
            }
        }
    }
}

@Composable
fun OptionsList(
    options: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp)
        ) {
            itemsIndexed(options) { index, label ->
                ListItem(
                    headlineContent = { Text(label) },
                    supportingContent = { Text(if (index == selected) "Selected" else "Tap to select") },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelect(index) }
                )
                Divider()
            }
        }
    }
}

@Composable
fun DetailPane(
    title: String,
    modifier: Modifier = Modifier
) {
    Box(modifier) {
        Surface(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .wrapContentHeight(),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp,
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(title, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(8.dp))
                Text(
                    "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat."
                )
                Spacer(Modifier.height(12.dp))

            }
        }
    }
}