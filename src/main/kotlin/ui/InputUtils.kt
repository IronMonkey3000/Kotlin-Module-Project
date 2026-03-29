package ui

object InputUtils {

    fun readNotEmptyLine(message: String): String {
        while (true) {
            println(message)
            val input = readln().trim()

            if (input.isNotEmpty()) {
                return input
            }

            println("Пустой ввод недопустим.")
        }
    }

    fun readMenuItem(maxItem: Int): Int {
        while (true) {
            val input = readln().trim()
            val number = input.toIntOrNull()

            if (number == null) {
                println("Нужно ввести цифру.")
                continue
            }

            if (number !in 0..maxItem) {
                println("Такого пункта меню нет.")
                continue
            }

            return number
        }
    }
}