package com.example.kopapirollo

import android.app.GameState
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.kopapirollo.ui.theme.KopapirolloTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KopapirolloTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerpadding ->
                    Jatek(Modifier.padding(innerpadding))
                }
            }
        }
    }
}

@Composable
fun Jatek(modifier: Modifier = Modifier) {
    val gameStates = listOf("Game", "Win", "Lose", "Draw")
    val choices = mapOf(
        "rock" to 0,
        "paper" to 1,
        "scissors" to 2
    )
    var userScore by remember { mutableIntStateOf(0) }
    var gameState by remember { mutableStateOf(gameStates[0]) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                when (gameState) {
                    "Win" -> Color(0xFF90FD72)
                    "Lose" -> Color(0xFFF55F5F)
                    "Draw" -> Color(0xFF969696)
                    else -> Color(0xFFFFFFFF)
                }
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )
    {
        if (gameState == "Game") {
            GameState(
                choices = choices,
                onChoiceSelected = { userChoice ->
                    val computerChoice = (0..2).random()
                    when {
                        userChoice == computerChoice -> gameState = "Draw"
                        (userChoice == 0 && computerChoice == 2) ||
                                (userChoice == 1 && computerChoice == 0) ||
                                (userChoice == 2 && computerChoice == 1) -> {
                            gameState = "Win"
                            userScore++
                        }

                        else -> {gameState = "Lose"
                        if (userScore > 0) userScore--
                        }
                    }
                },
                userScore = userScore
            )
        } else {
            EredmenyAllapot(
                gameState = gameState,
                userScore = userScore,
                onPlayAgain = {
                    gameState = "Game"
                }
            )
        }
    }

}

@Composable()
fun GameState(
    choices: Map<String, Int>,
    onChoiceSelected: (Int) -> Unit,
    userScore: Int,
) {
    Column(modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Válassz")
        choices.forEach { (choice, value) ->
            JatekGomb(onClick = { onChoiceSelected(value) }, gombSzoveg = choice)
        }
        Text(text = "Pontszám: $userScore")
    }
}

@Composable()
fun JatekGomb(onClick: () -> Unit, gombSzoveg: String) {
    Button(onClick = onClick) {
        Text(text = gombSzoveg)
    }
}

@Composable()
fun EredmenyAllapot(
    gameState: String,
    userScore: Int,
    onPlayAgain: () -> Unit,
) {
    when (gameState) {
        "Win" -> Eredmeny("Nyertél!", userScore, onPlayAgain)
        "Lose" -> Eredmeny("Vesztettél!", userScore, onPlayAgain)
        "Draw" -> Eredmeny("Döntetlen!", userScore, onPlayAgain)
    }
}

@Composable()
fun Eredmeny(
    uzenet: String,
    userScore: Int,
    onPlayAgain: () -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = uzenet)
        Text(text = "Pontszám: $userScore")
        JatekGomb(onClick = onPlayAgain, gombSzoveg = "Újra")
    }
}




