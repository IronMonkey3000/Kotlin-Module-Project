package service

import model.Archive
import model.Note
import ui.InputUtils

class NotesApp {

    private val archives = mutableListOf<Archive>()

    fun start() {
        while (true) {
            val items = mutableListOf<String>()
            items.add("Создать архив")

            for (archive in archives) {
                items.add(archive.name)
            }

            items.add("Выход")

            val choice = showMenu("Список архивов:", items)

            when {
                choice == 0 -> createArchive()
                choice == items.lastIndex -> {
                    println("Программа завершена.")
                    return
                }
                else -> openArchive(archives[choice - 1])
            }
        }
    }

    private fun createArchive() {
        val archiveName = InputUtils.readNotEmptyLine("Введите имя архива:")
        archives.add(Archive(archiveName))
        println("Архив создан.")
    }

    private fun openArchive(archive: Archive) {
        while (true) {
            val items = mutableListOf<String>()
            items.add("Создать заметку")

            for (note in archive.notes) {
                items.add(note.name)
            }

            items.add("Назад")

            val choice = showMenu("Архив: ${archive.name}", items)

            when {
                choice == 0 -> createNote(archive)
                choice == items.lastIndex -> return
                else -> openNote(archive.notes[choice - 1])
            }
        }
    }

    private fun createNote(archive: Archive) {
        val noteName = InputUtils.readNotEmptyLine("Введите название заметки:")
        val noteText = InputUtils.readNotEmptyLine("Введите текст заметки:")

        archive.notes.add(Note(noteName, noteText))
        println("Заметка создана.")
    }

    private fun openNote(note: Note) {
        while (true) {
            println()
            println("Заметка: ${note.name}")
            println("Текст заметки:")
            println(note.text)

            val choice = showMenu("Меню заметки:", listOf("Назад"))

            if (choice == 0) {
                return
            }
        }
    }

    private fun showMenu(title: String, items: List<String>): Int {
        println()
        println(title)

        for (i in items.indices) {
            println("$i. ${items[i]}")
        }

        return InputUtils.readMenuItem(items.lastIndex)
    }
}