package in.rentapartner.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class Partner(val name: String, val age: Int, val about: String, val rate: String)
data class Booking(val partner: String, val date: String, val status: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RentPartnerApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RentPartnerApp() {
    val partners = listOf(
        Partner("Aarav", 25, "Coffee, conversation aur city outings", "₹499 / session"),
        Partner("Simran", 24, "Books, cafes aur friendly company", "₹499 / session"),
        Partner("Kabir", 27, "Movies, food aur local outings", "₹499 / session")
    )
    var tab by remember { mutableStateOf("Home") }
    var selected by remember { mutableStateOf<Partner?>(null) }
    var bookings by remember { mutableStateOf(listOf<Booking>()) }
    var showRegister by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("Customer") }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = {
                    Column {
                        Text("Rent a Partner", fontWeight = FontWeight.Bold)
                        Text("Ludhiana • Safe companionship", style = MaterialTheme.typography.labelSmall)
                    }
                })
            },
            bottomBar = {
                NavigationBar {
                    listOf("Home", "Bookings", "Register", "Admin").forEach { item ->
                        NavigationBarItem(
                            selected = tab == item,
                            onClick = { tab = item },
                            icon = { Text(when(item) { "Home" -> "⌂"; "Bookings" -> "▣"; "Register" -> "+"; else -> "⚙" }) },
                            label = { Text(item) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                when (tab) {
                    "Home" -> {
                        Text("Meet people. Spend time. Stay respectful.", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        Text("18+ only • Public meetups • No sexual services", style = MaterialTheme.typography.bodySmall)
                        Spacer(Modifier.height(16.dp))
                        Text("Available profiles", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(partners) { p ->
                                Card(Modifier.fillMaxWidth()) {
                                    Column(Modifier.padding(16.dp)) {
                                        Text("${p.name}, ${p.age}", style = MaterialTheme.typography.titleLarge)
                                        Text(p.about)
                                        Text(p.rate, fontWeight = FontWeight.Bold)
                                        Spacer(Modifier.height(8.dp))
                                        Button(onClick = { selected = p }, modifier = Modifier.fillMaxWidth()) {
                                            Text("Request booking")
                                        }
                                    }
                                }
                            }
                        }
                    }
                    "Bookings" -> {
                        Text("My booking requests", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        if (bookings.isEmpty()) Text("Abhi koi booking request nahi hai.")
                        bookings.forEach { b ->
                            Card(Modifier.fillMaxWidth().padding(top = 8.dp)) {
                                Column(Modifier.padding(12.dp)) {
                                    Text(b.partner, fontWeight = FontWeight.Bold)
                                    Text("Date: ${b.date}")
                                    Text("Status: ${b.status}")
                                }
                            }
                        }
                    }
                    "Register" -> {
                        Text("Create account", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        OutlinedTextField(name, { name = it }, label = { Text("Full name") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(age, { age = it }, label = { Text("Age (18+)") }, modifier = Modifier.fillMaxWidth())
                        Spacer(Modifier.height(8.dp))
                        Text("Account type")
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(role == "Customer", { role = "Customer" }); Text("Customer")
                            Spacer(Modifier.width(16.dp))
                            RadioButton(role == "Partner", { role = "Partner" }); Text("Partner")
                        }
                        Text("Partner registration fee: ₹499", fontWeight = FontWeight.Bold)
                        Text("Payment gateway setup pending. Do not collect payment through this screen.")
                        Button(
                            onClick = { showRegister = true },
                            enabled = name.isNotBlank() && (age.toIntOrNull() ?: 0) >= 18,
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Continue") }
                        if (showRegister) {
                            AlertDialog(
                                onDismissRequest = { showRegister = false },
                                confirmButton = { TextButton(onClick = { showRegister = false }) { Text("OK") } },
                                title = { Text("Registration details saved on this device") },
                                text = { Text("$name • $role. Online account creation and secure storage need backend setup.") }
                            )
                        }
                    }
                    "Admin" -> {
                        Text("Admin overview", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Booking requests on this device: ${bookings.size}")
                        Text("This is a local preview of the admin area. Secure admin login and cloud dashboard need backend setup.")
                    }
                }
            }
        }
        selected?.let { p ->
            AlertDialog(
                onDismissRequest = { selected = null },
                title = { Text("Request ${p.name}") },
                text = { Text("Aap ${p.name} ke saath public place par friendly meetup request kar rahe hain. Final date/time admin confirmation ke baad hoga.") },
                confirmButton = {
                    TextButton(onClick = {
                        bookings = bookings + Booking(p.name, "To be confirmed", "Pending admin confirmation")
                        selected = null
                        tab = "Bookings"
                    }) { Text("Send request") }
                },
                dismissButton = { TextButton(onClick = { selected = null }) { Text("Cancel") } }
            )
        }
    }
}
