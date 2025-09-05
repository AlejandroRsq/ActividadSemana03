package com.example.actividadsemana03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.actividadsemana03.ui.theme.ActividadSemana03Theme

// --- MODELOS ---
data class Pokemon(val name: String, val url: String, val type: String)

// --- DATOS SIMULADOS ---
val pokemonList = listOf(
    Pokemon("bulbasaur", "https://pokeapi.co/api/v2/pokemon/1/", "Planta/Veneno"),
    Pokemon("ivysaur", "https://pokeapi.co/api/v2/pokemon/2/", "Planta/Veneno"),
    Pokemon("venusaur", "https://pokeapi.co/api/v2/pokemon/3/", "Planta/Veneno"),
    Pokemon("charmander", "https://pokeapi.co/api/v2/pokemon/4/", "Fuego"),
    Pokemon("charmeleon", "https://pokeapi.co/api/v2/pokemon/5/", "Fuego"),
    Pokemon("charizard", "https://pokeapi.co/api/v2/pokemon/6/", "Fuego/Volador"),
    Pokemon("squirtle", "https://pokeapi.co/api/v2/pokemon/7/", "Agua"),
    Pokemon("wartortle", "https://pokeapi.co/api/v2/pokemon/8/", "Agua"),
    Pokemon("blastoise", "https://pokeapi.co/api/v2/pokemon/9/", "Agua"),
    Pokemon("caterpie", "https://pokeapi.co/api/v2/pokemon/10/", "Bicho"),
    Pokemon("metapod", "https://pokeapi.co/api/v2/pokemon/11/", "Bicho"),
    Pokemon("butterfree", "https://pokeapi.co/api/v2/pokemon/12/", "Bicho/Volador"),
    Pokemon("weedle", "https://pokeapi.co/api/v2/pokemon/13/", "Bicho/Veneno"),
    Pokemon("kakuna", "https://pokeapi.co/api/v2/pokemon/14/", "Bicho/Veneno"),
    Pokemon("beedrill", "https://pokeapi.co/api/v2/pokemon/15/", "Bicho/Veneno"),
    Pokemon("pidgey", "https://pokeapi.co/api/v2/pokemon/16/", "Normal/Volador"),
    Pokemon("pidgeotto", "https://pokeapi.co/api/v2/pokemon/17/", "Normal/Volador"),
    Pokemon("pidgeot", "https://pokeapi.co/api/v2/pokemon/18/", "Normal/Volador"),
    Pokemon("rattata", "https://pokeapi.co/api/v2/pokemon/19/", "Normal"),
    Pokemon("raticate", "https://pokeapi.co/api/v2/pokemon/20/", "Normal")
)

// --- MAPA DE COLORES POR TIPO ---
fun getPokemonColor(type: String): Color {
    return when {
        type.contains("Planta", ignoreCase = true) -> Color(0xFF78C850)
        type.contains("Fuego", ignoreCase = true) -> Color(0xFFF08030)
        type.contains("Agua", ignoreCase = true) -> Color(0xFF6890F0)
        type.contains("Bicho", ignoreCase = true) -> Color(0xFFA8B820)
        type.contains("Volador", ignoreCase = true) -> Color(0xFFA890F0)
        type.contains("Normal", ignoreCase = true) -> Color(0xFFA8A878)
        else -> Color.LightGray
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ActividadSemana03Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PokemonList(
                        pokemons = pokemonList,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// --- COMPOSABLE DE LISTA ---
@Composable
fun PokemonList(pokemons: List<Pokemon>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(pokemons) { pokemon ->
            PokemonCard(pokemon)
        }
    }
}

// --- TARJETA INDIVIDUAL ---
@Composable
fun PokemonCard(pokemon: Pokemon) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = getPokemonColor(pokemon.type)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = pokemon.name.replaceFirstChar { it.uppercase() },
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = pokemon.type,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Yellow
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = pokemon.url,
                fontSize = 12.sp,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PokemonListPreview() {
    ActividadSemana03Theme {
        PokemonList(pokemons = pokemonList)
    }
}
