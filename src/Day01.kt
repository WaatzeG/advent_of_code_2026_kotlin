import kotlin.test.assertEquals

fun main() {
    fun part1(input: List<String>): Int {
        return input
            .map { it.toInt() }
            .groupBy { it }
            .asSequence()
            .map { it.key to it.value.size }
            .sortedByDescending { it.second }
            .take(3)
            .map { it.first }
            .fold(1){acc, num -> acc * num }
    }

    fun part2(input: List<String>): Int {
        return input
            .map { it.toInt() }
            .groupBy { it }
            .asSequence()
            .map { it.key to it.value.size }
            .sortedBy { it.second }
            .take(3)
            .map { it.first }
            .fold(1){acc, num -> acc * num }
    }

    // Check sample input before continuing
    val testInput = readInput("Day01_test")
    assertEquals(186276, part1(testInput))

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
