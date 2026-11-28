
package com.mechess.app

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LightSquare = Color(0xFFE8DCC8)
private val DarkSquare = Color(0xFF779B83)

private val initialBoard = listOf(
    listOf("♜","♞","♝","♛","♚","♝","♞","♜"),
    listOf("♟","♟","♟","♟","♟","♟","♟","♟"),
    listOf("","","","","","","",""),
    listOf("","","","","","","",""),
    listOf("","","","","","","",""),
    listOf("","","","","","","",""),
    listOf("♙","♙","♙","♙","♙","♙","♙","♙"),
    listOf("♖","♘","♗","♕","♔","♗","♘","♖")
)

@Composable
fun ChessBoard() {
    var board by remember { mutableStateOf(initialBoard) }
    var selected by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF101820), RoundedCornerShape(12.dp))
            .padding(4.dp)
    ) {
        for (row in 0..7) {
            Row(modifier = Modifier.fillMaxWidth()) {
                for (col in 0..7) {
                    val piece = board[row][col]
                    val isSelected = selected == Pair(row, col)

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .background(
                                if (isSelected) Color(0xFFE5C45B)
                                else if ((row + col) % 2 == 0) LightSquare
                                else DarkSquare
                            )
                            .clickable {
                                val current = selected

                                if (current == null) {
                                    if (piece.isNotEmpty()) {
                                        selected = Pair(row, col)
                                    }
                                } else {
                                    val updated = board.map { it.toMutableList() }
                                        .toMutableList()

                                    updated[row][col] = board[current.first][current.second]
                                    updated[current.first][current.second] = ""

                                    board = updated.map { it.toList() }
                                    selected = null
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = piece,
                            fontSize = 29.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (piece in listOf("♙","♖","♘","♗","♕","♔"))
                                Color.White else Color(0xFF202020)
                        )
                    }
                }
            }
        }
    }
}
