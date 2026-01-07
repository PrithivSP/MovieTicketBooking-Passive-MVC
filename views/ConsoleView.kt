package views

import kotlinx.coroutines.Job
import kotlinx.coroutines.delay

const val MOVIE_TABLE_PER_ROW_SIZE = 5

const val MOVIE_TABLE_BORDER =
    "+------+--------------------------------+-----------------+------------+------------+------------+"

const val MOVIE_TABLE_HEADER_FORMAT =
    "| %-4s | %-30s | %-15s | %-10s | %-10s | %-10s |"

const val  MOVIE_TABLE_ROW_FORMAT =
    "| %-4d | %-30s | %-15s | %-10s | %-10s | %-10s |"

const val THEATER_TABLE_BORDER =
    "+------+---------------------------+--------------------------------+-----------------+"

const val THEATER_TABLE_HEADER_FORMAT =
    "| %-4s | %-25s | %-30s | %-15s |"

const val THEATER_TABLE_ROW_FORMAT =
    "| %-4d | %-25s | %-30s | %-15s |"


class ConsoleView {
    companion object {

        fun printHeader(header: String) {
            println("\n=====================================")
            println("         $header")
            println("=====================================\n")
        }

        fun printInvalidOptions() {
            println("Invalid choice.")
        }

        fun printInputNotValid(prompt: String) {
            println("Invalid $prompt format")
        }

        fun printGoBackMessage() {
            println("Enter 0 at any point to go back.")
        }

        fun printMessage(message: String) {
            println(message)
        }

        suspend fun showLoader(message: String, job: Job) {
            val width = 20
            var progress = 0

            println()
            while (job.isActive) {
                val filled = progress % (width + 1)
                val bar = "=".repeat(filled) + ">".padEnd(width - filled, ' ')
                print("\r${message} [$bar]")
                delay(100)
                progress++
            }
            print("\r${message} done.                     ")
            println()
        }

    }
}