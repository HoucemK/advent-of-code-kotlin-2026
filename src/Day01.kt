fun main() {
    fun part1(input: List<String>) =
        input
            .groupingBy { it.toInt() }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .reduceOrNull { acc, key -> acc * key } ?: 0


    fun part2(input: List<String>) =
        input
            .groupingBy { it.toInt() }
            .eachCount()
            .entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .reduceOrNull { acc, key -> acc * key } ?: 0

    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
