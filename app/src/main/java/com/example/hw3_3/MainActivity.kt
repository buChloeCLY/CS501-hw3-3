package com.example.hw3_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hw3_3.ui.theme.Hw33Theme
import kotlinx.coroutines.launch

data class Contact(val name: String, val phone: String)
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalFoundationApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Hw33Theme {
                ContactListScreen()
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ContactListScreen() {
    val contacts = remember { sampleContacts }
    val groupedContacts = contacts.groupBy { it.name.first() } // group alphabetically
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        floatingActionButton = {
            // FAB appears when scrolled past 10 items
            if (listState.firstVisibleItemIndex > 10) {
                FloatingActionButton(
                    onClick = {
                        coroutineScope.launch {
                            listState.animateScrollToItem(0) // Smooth scroll to top
                        }
                    }
                ) {
                    Icon(Icons.Default.ArrowUpward, contentDescription = "Scroll to Top")
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            // Convert to sorted map, iterate through each letter group
            groupedContacts.toSortedMap().forEach { (initial, contactsForLetter) ->
                // Sticky header
                stickyHeader {
                    Text(
                        text = initial.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFCCCCCC))
                            .padding(8.dp)
                    )
                }

                // Current letter section
                items(contactsForLetter) { contact ->
                    ContactCard(contact = contact)
                }
            }
        }
    }
}

@Composable
fun ContactCard(contact: Contact) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                text = contact.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = contact.phone,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )
        }
    }
}

val sampleContacts = listOf(
    Contact("Tegan Hutchinson", "+1 0000000001"),
    Contact("Abby Love", "+1 0000000002"),
    Contact("Briony Castillo", "+1 0000000003"),
    Contact("Shanice Fowler", "+1 0000000004"),
    Contact("Trey Gentry", "+1 0000000005"),
    Contact("Sonia Holmes", "+1 0000000006"),
    Contact("Tessa Sharp", "+1 0000000007"),
    Contact("Rajan Sanders", "+1 0000000008"),
    Contact("Maeve Haas", "+1 0000000009"),
    Contact("Livia Mcgowan", "+1 0000000010"),
    Contact("Elijah Lynn", "+1 0000000011"),
    Contact("Henri Houston", "+1 0000000012"),
    Contact("Sydney Curtis", "+1 0000000013"),
    Contact("Lola Jordan", "+1 0000000014"),
    Contact("Jonas Cameron", "+1 0000000015"),
    Contact("Stevie Holland", "+1 0000000016"),
    Contact("Sandra Bowman", "+1 0000000017"),
    Contact("Lila White", "+1 0000000018"),
    Contact("Enzo Solis", "+1 0000000019"),
    Contact("Lucinda Huffman", "+1 0000000020"),
    Contact("Keisha Mora", "+1 0000000021"),
    Contact("Annabella Strong", "+1 0000000022"),
    Contact("Anna Banks", "+1 0000000023"),
    Contact("Elif Valentine", "+1 0000000024"),
    Contact("Kevin Riggs", "+1 0000000025"),
    Contact("Peter Duncan", "+1 0000000026"),
    Contact("Eden Hahn", "+1 0000000027"),
    Contact("Mohamed Harrison", "+1 0000000028"),
    Contact("Mahnoor Mclaughlin", "+1 0000000029"),
    Contact("Beatrice Fulton", "+1 0000000030"),
    Contact("Seamus Bass", "+1 0000000031"),
    Contact("Mina Leach", "+1 0000000032"),
    Contact("Jasper Beasley", "+1 0000000033"),
    Contact("Maia Perkins", "+1 0000000034"),
    Contact("Micheal Wood", "+1 0000000035"),
    Contact("Daniella Jimenez", "+1 0000000036"),
    Contact("Isra Rosario", "+1 0000000037"),
    Contact("Mari Savage", "+1 0000000038"),
    Contact("Guy Valencia", "+1 0000000039"),
    Contact("Syeda Colon", "+1 0000000040"),
    Contact("Kiara Ramsey", "+1 0000000041"),
    Contact("Betty Mcdonald", "+1 0000000042"),
    Contact("Jacques Harris", "+1 0000000043"),
    Contact("Iqra Hopkins", "+1 0000000044"),
    Contact("Tomasz Black", "+1 0000000045"),
    Contact("Tabitha Hatfield", "+1 0000000046"),
    Contact("Jacqueline Christensen", "+1 0000000047"),
    Contact("Kyron Tyler", "+1 0000000048"),
    Contact("Alyssia Horne", "+1 0000000049"),
    Contact("Rabia Hill", "+1 0000000050")
)

@Preview(showBackground = true)
@Composable
fun ContactListScreenPreview() {
    Hw33Theme {
        ContactListScreen()
    }
}