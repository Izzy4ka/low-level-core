package org.example.bitwise

import kotlin.experimental.and

const val MASK: Long = 1L
const val WHITE: Byte = 1
const val BLACK: Byte = 2

class BitboardEngine(
    private var whitePawns: Long = 0L,
    private var blackPawns: Long = 0L
) {

    fun setPawn(squareIndex: Int, colorFlag: Byte) {
        require(squareIndex in 0..63) {
            "Индекс вне доски: $squareIndex"
        }

        val temp = MASK shl squareIndex

        if (colorFlag and WHITE != 0.toByte()) {
            whitePawns = whitePawns or temp
            return
        }

        if (colorFlag and BLACK != 0.toByte()) {
            blackPawns = blackPawns or temp
        }
    }

    fun hasPawn(squareIndex: Int, colorFlag: Byte): Boolean {
        require(squareIndex in 0..63) {
            "Индекс вне доски: $squareIndex"
        }

        val temp = MASK shl squareIndex

        if ((colorFlag and WHITE) != 0.toByte()) {
            return (whitePawns and temp) != 0L
        }
        if ((colorFlag and BLACK) != 0.toByte()) {
            return (blackPawns and temp) != 0L
        }

        return false
    }

    fun movePawn(fromIndex: Int, toIndex: Int, colorFlag: Byte) {
        require(fromIndex in 0..63 && toIndex in 0..63) { "Индексы вне доски: from=$fromIndex, to=$toIndex" }
        val moveMask = (MASK shl fromIndex) or (MASK shl toIndex)

        if ((colorFlag and WHITE) != 0.toByte()) {
            whitePawns = whitePawns xor moveMask
        } else if ((colorFlag and BLACK) != 0.toByte()) {
            blackPawns = blackPawns xor moveMask
        }
    }

    fun getEmptySquares(): Long {
        return (whitePawns or blackPawns).inv()
    }

    fun countPawns(colorFlag: Byte): Int {
        var x = if ((colorFlag and WHITE) != 0.toByte()) whitePawns else blackPawns
        var count = 0

        while (x != 0L) {
            x = x and (x - 1)
            count++
        }
        return count
    }

    fun getWhiteSinglePushes(): Long {
        val forwardSteps = whitePawns shl 8
        return forwardSteps and getEmptySquares()
    }

    fun printBoard() {
        for (row in 7 downTo 0) {
            for (col in 0..7) {
                val index = row * 8 + col
                val element = when {
                    hasPawn(index, WHITE) -> "W"
                    hasPawn(index, BLACK) -> "B"
                    else -> "."
                }
                print("$element ")
            }
            println()
        }
        println("--------------")
    }

    fun printBoard(boardMask: Long) {
        for (row in 7 downTo 0) {
            for (col in 0..7) {
                val index = row * 8 + col
                val temp = MASK shl index
                val element = if ((boardMask and temp) != 0L) "X" else "."
                print("$element ")
            }
            println()
        }
        println("--------------")
    }
}