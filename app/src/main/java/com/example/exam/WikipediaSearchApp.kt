package com.example.exam

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL

// Custom Purple & Black Theme Colors
private val DarkBackground = Color(0xFF0F0E17)
private val DeepPurple = Color(0xFF7F5AF0)
private val LightPurple = Color(0xFFBB86FC)
private val CardBackground = Color(0xFF16161E)
private val TextWhite = Color(0xFFFFFFFE)
private val TextGray = Color(0xFF94A1B2)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WikipediaSearchApp() {
    var query by remember { mutableStateOf("") }
    var results by remember { mutableStateOf(listOf<WikiResult>()) }
    var isLoading by remember { mutableStateOf(false) }
    var selectedTitle by remember { mutableStateOf<String?>(null) }
    var topicContent by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = if (selectedTitle == null) "WIKI SEARCH" else "ARTICLE",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = DeepPurple,
                        letterSpacing = 2.sp
                    )
                },
                navigationIcon = {
                    if (selectedTitle != null) {
                        IconButton(onClick = { 
                            selectedTitle = null
                            topicContent = null
                        }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = DeepPurple)
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = DarkBackground
                )
            )
        },
        containerColor = DarkBackground
    ) { paddingValues ->
        Box(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()) {
            
            if (selectedTitle != null) {
                // Topic detail view (Native Extract)
                if (topicContent == null) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = DeepPurple)
                    }
                    LaunchedEffect(selectedTitle) {
                        topicContent = fetchWikiContent(selectedTitle!!)
                    }
                } else {
                    TopicDetailView(title = selectedTitle!!, content = topicContent!!)
                }
            } else {
                // Search Screen
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp)
                ) {
                    // Enhanced Search Bar
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        placeholder = { Text("Search anything...", color = TextGray) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(CardBackground, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = DeepPurple,
                            unfocusedBorderColor = Color.Transparent,
                            cursorColor = DeepPurple,
                            focusedTextColor = TextWhite,
                            unfocusedTextColor = TextWhite
                        ),
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    if (query.isNotBlank()) {
                                        scope.launch {
                                            isLoading = true
                                            results = searchWikipedia(query)
                                            isLoading = false
                                        }
                                    }
                                },
                                modifier = Modifier
                                    .background(DeepPurple, RoundedCornerShape(12.dp))
                                    .size(40.dp)
                            ) {
                                Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                            }
                        },
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    if (isLoading) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = DeepPurple)
                        }
                    } else if (results.isEmpty() && query.isNotEmpty() && !isLoading) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("No results found", color = TextGray)
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(bottom = 20.dp)
                        ) {
                            items(results) { result ->
                                WikiResultCard(result) {
                                    selectedTitle = result.title
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WikiResultCard(result: WikiResult, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = result.title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                ),
                color = LightPurple
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = result.snippet,
                style = MaterialTheme.typography.bodyMedium,
                color = TextGray,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun TopicDetailView(title: String, content: String) {
    SelectionContainer {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp)
        ) {
            item {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = LightPurple,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                Divider(color = DeepPurple.copy(alpha = 0.3f))
                Spacer(modifier = Modifier.height(16.dp))
            }
            item {
                Text(
                    text = content,
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextWhite,
                    lineHeight = 28.sp
                )
            }
            item {
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

data class WikiResult(val title: String, val snippet: String)

suspend fun searchWikipedia(query: String): List<WikiResult> = withContext(Dispatchers.IO) {
    try {
        // Added redirects=1 to handle search redirects
        val url = "https://en.wikipedia.org/w/api.php?action=query&format=json&list=search&srsearch=${query.replace(" ", "%20")}&redirects=1"
        val response = URL(url).readText()
        val jsonObject = JSONObject(response)
        val queryObj = jsonObject.getJSONObject("query")
        val searchArray = queryObj.getJSONArray("search")
        
        val resultsList = mutableListOf<WikiResult>()
        for (i in 0 until searchArray.length()) {
            val item = searchArray.getJSONObject(i)
            val title = item.getString("title")
            val snippet = item.getString("snippet").replace(Regex("<.*?>"), "") // Remove HTML tags
            resultsList.add(WikiResult(title, snippet))
        }
        resultsList
    } catch (e: Exception) {
        emptyList()
    }
}

suspend fun fetchWikiContent(title: String): String = withContext(Dispatchers.IO) {
    try {
        // Using a more robust query to get the full extract in plain text
        val url = "https://en.wikipedia.org/w/api.php?action=query&prop=extracts&titles=${title.replace(" ", "%20")}&explaintext=1&format=json&redirects=1"
        val response = URL(url).readText()
        val jsonObject = JSONObject(response)
        val pages = jsonObject.getJSONObject("query").getJSONObject("pages")
        val firstKey = pages.keys().next()
        val page = pages.getJSONObject(firstKey)
        
        if (page.has("extract")) {
            page.getString("extract")
        } else {
            "No content available for this topic."
        }
    } catch (e: Exception) {
        "Failed to load content: ${e.message}"
    }
}
