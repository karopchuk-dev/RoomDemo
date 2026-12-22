package com.masters.roomdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masters.roomdemo.ui.theme.RoomDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RoomDemoTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    ScreenSetup(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ScreenSetup(modifier: Modifier = Modifier) {
    MainScreen(
        modifier = modifier,
        products = emptyList(),
        onAdd = { _, _ -> },
        onSearch = {},
        onDelete = {},
        onClear = {}
    )
}

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    products: List<Product>,
    onAdd: (String, Int) -> Unit,
    onSearch: (String) -> Unit,
    onDelete: (String) -> Unit,
    onClear: () -> Unit
) {
    var productName by rememberSaveable { mutableStateOf("") }
    var productQuantity by rememberSaveable { mutableStateOf("") }

    val quantity = productQuantity.toIntOrNull()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CustomTextField(
            title = "Product Name",
            textState = productName,
            onTextChange = { productName = it },
            keyboardType = KeyboardType.Text
        )

        CustomTextField(
            title = "Quantity",
            textState = productQuantity,
            onTextChange = { productQuantity = it },
            keyboardType = KeyboardType.Number
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Button(
                onClick = {
                    if (quantity != null && quantity >= 0) {
                        onAdd(productName.trim(), quantity)
                    }
                },
                enabled = productName.isNotBlank() &&
                        quantity != null && quantity >= 0,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Add", fontSize = 12.sp)
            }

            Button(
                onClick = { onSearch(productName.trim()) },
                enabled = productName.isNotBlank(),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Search", fontSize = 12.sp)
            }

            Button(
                onClick = { onDelete(productName.trim()) },
                enabled = productName.isNotBlank(),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Delete", fontSize = 12.sp)
            }

            Button(
                onClick = {
                    productName = ""
                    productQuantity = ""
                    onClear()
                },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Clear", fontSize = 12.sp)
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            item {
                TitleRow("ID", "Product", "Quantity")
            }

            items(products, key = { it.id }) { product ->
                ProductRow(
                    id = product.id,
                    name = product.productName,
                    quantity = product.quantity
                )
            }
        }
    }
}

@Composable
fun TitleRow(head1: String, head2: String, head3: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(8.dp)
    ) {
        Text(
            text = head1,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.weight(0.15f)
        )

        Text(
            text = head2,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.weight(0.55f)
        )

        Text(
            text = head3,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.weight(0.30f)
        )
    }
}

@Composable
fun ProductRow(id: Int, name: String, quantity: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = id.toString(),
            modifier = Modifier.weight(0.15f)
        )

        Text(
            text = name,
            modifier = Modifier.weight(0.55f)
        )

        Text(
            text = quantity.toString(),
            modifier = Modifier.weight(0.30f)
        )
    }
}

@Composable
fun CustomTextField(
    title: String,
    textState: String,
    onTextChange: (String) -> Unit,
    keyboardType: KeyboardType
) {
    OutlinedTextField(
        value = textState,
        onValueChange = onTextChange,
        label = { Text(title) },
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}package com.masters.roomdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masters.roomdemo.ui.theme.RoomDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RoomDemoTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    ScreenSetup(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ScreenSetup(modifier: Modifier = Modifier) {
    MainScreen(
        modifier = modifier,
        products = emptyList(),
        onAdd = { _, _ -> },
        onSearch = {},
        onDelete = {},
        onClear = {}
    )
}

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    products: List<Product>,
    onAdd: (String, Int) -> Unit,
    onSearch: (String) -> Unit,
    onDelete: (String) -> Unit,
    onClear: () -> Unit
) {
    var productName by rememberSaveable { mutableStateOf("") }
    var productQuantity by rememberSaveable { mutableStateOf("") }

    val quantity = productQuantity.toIntOrNull()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CustomTextField(
            title = "Product Name",
            textState = productName,
            onTextChange = { productName = it },
            keyboardType = KeyboardType.Text
        )

        CustomTextField(
            title = "Quantity",
            textState = productQuantity,
            onTextChange = { productQuantity = it },
            keyboardType = KeyboardType.Number
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Button(
                onClick = {
                    if (quantity != null && quantity >= 0) {
                        onAdd(productName.trim(), quantity)
                    }
                },
                enabled = productName.isNotBlank() &&
                        quantity != null && quantity >= 0,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Add", fontSize = 12.sp)
            }

            Button(
                onClick = { onSearch(productName.trim()) },
                enabled = productName.isNotBlank(),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Search", fontSize = 12.sp)
            }

            Button(
                onClick = { onDelete(productName.trim()) },
                enabled = productName.isNotBlank(),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Delete", fontSize = 12.sp)
            }

            Button(
                onClick = {
                    productName = ""
                    productQuantity = ""
                    onClear()
                },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Clear", fontSize = 12.sp)
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            item {
                TitleRow("ID", "Product", "Quantity")
            }

            items(products, key = { it.id }) { product ->
                ProductRow(
                    id = product.id,
                    name = product.productName,
                    quantity = product.quantity
                )
            }
        }
    }
}

@Composable
fun TitleRow(head1: String, head2: String, head3: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(8.dp)
    ) {
        Text(
            text = head1,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.weight(0.15f)
        )

        Text(
            text = head2,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.weight(0.55f)
        )

        Text(
            text = head3,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.weight(0.30f)
        )
    }
}

@Composable
fun ProductRow(id: Int, name: String, quantity: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = id.toString(),
            modifier = Modifier.weight(0.15f)
        )

        Text(
            text = name,
            modifier = Modifier.weight(0.55f)
        )

        Text(
            text = quantity.toString(),
            modifier = Modifier.weight(0.30f)
        )
    }
}

@Composable
fun CustomTextField(
    title: String,
    textState: String,
    onTextChange: (String) -> Unit,
    keyboardType: KeyboardType
) {
    OutlinedTextField(
        value = textState,
        onValueChange = onTextChange,
        label = { Text(title) },
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}