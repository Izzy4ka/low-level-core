package org.example

import org.example.bitwise.BLACK
import org.example.bitwise.BitboardEngine
import org.example.bitwise.WHITE

fun main() {
    val engine = BitboardEngine()

    engine.setPawn(8, WHITE)
    engine.setPawn(16, BLACK)

    engine.setPawn(10, BLACK)

    println("Текущая доска:")
    engine.printBoard()

    // Получаем маску возможных ходов
    val validMoves = engine.getWhiteSinglePushes()
    println("ВАЛИДНЫЕ ХОДЫ")
    engine.printBoard(validMoves)
}