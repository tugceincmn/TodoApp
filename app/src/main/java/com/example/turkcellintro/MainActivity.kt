package com.example.turkcellintro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.turkcellintro.model.Todo
import com.example.turkcellintro.viewmodel.ToDoListViewModel

sealed class Screen(val route: String) {
    data object Register : Screen("register")
    data object Homepage : Screen("homepage")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold { paddingValues ->
                MyNavigatableApp(Modifier.padding(paddingValues))
            }
        }
    }
}

@Composable
fun MyNavigatableApp(modifier: Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Homepage.route) {
        composable(Screen.Homepage.route) { Homepage(modifier) }
    }
}

@Composable
fun Homepage(modifier: Modifier) {
    val todoViewModel: ToDoListViewModel = viewModel()
    val todos by todoViewModel.todos.collectAsState()
    val isLoading by todoViewModel.isLoading.collectAsState()
    val error by todoViewModel.error.collectAsState()

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        // Ekleme Bölümü
        AddToDo(onAdd = { title -> todoViewModel.addTodo(title) })

        Spacer(modifier = Modifier.height(16.dp))

        // Liste Bölümü
        when {
            isLoading -> { Text("Güncelleniyor...", modifier = Modifier.align(Alignment.CenterHorizontally)) }
            error != null -> { Text("Hata: $error", color = MaterialTheme.colorScheme.error) }
            else -> {
                ToDoList(todos, onDelete = { id -> todoViewModel.delete(id) })
            }
        }
    }
}

@Composable
fun AddToDo(onAdd: (String) -> Unit) {
    var text by remember { mutableStateOf("") }

    Row(verticalAlignment = Alignment.CenterVertically) {
        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Yeni Todo") },
            modifier = Modifier.weight(1f)
        )
        Button(
            onClick = {
                onAdd(text)
                text = "" // Inputu temizle
            },
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text("Ekle")
        }
    }
}

@Composable
fun ToDoList(toDoList: List<Todo>, onDelete: (Int) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        itemsIndexed(toDoList) { _, todo ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("${todo.id} - ${todo.title}")
                IconButton(onClick = { onDelete(todo.id) }) {
                    Icon(Icons.Default.Close, contentDescription = "Sil")
                }
            }
        }
    }
}