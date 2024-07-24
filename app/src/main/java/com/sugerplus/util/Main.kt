package com.sugerplus.util
fun main() {
    val rows = 5
    val cols = 6

    for (i in 0 until rows) {
        for (j in 0 until cols) {
            when {
                i == 0 && j == 4 -> print("E")
                i == 1 && (j in 1..2) -> print("D")
                i == 1 && j == 3 -> print("E")
                i == 2 && j == 0 -> print("E")
                i == 2 && (j in 1..3) -> print("D")
                i == 2 && j == 4 -> print("E")
                i == 3 && j == 0 -> print("E")
                i == 3 && (j in 1..3) -> print("D")
                i == 4 && j == 0 -> print("E")
                else -> print(" ")
            }
        }
        println()
    }
}
