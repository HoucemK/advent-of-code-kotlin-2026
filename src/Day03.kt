fun main() {

    fun isSquare(s: Pair<Int, Int>, map: List<String>, d: Int): Boolean {
        try {
            if (
                map[s.first + d][s.second] == '#'
                && map[s.first + d][s.second + d] == '#'
            )
                return true
        } catch (_: Exception) { }
        return false
    }

    fun part1(input: List<String>): Int {
        var result = 0
        input.forEachIndexed { index1, string ->
            string.forEachIndexed { index2, c ->
                for (i in index2 + 1..string.lastIndex) {
                    if (c == '#' && string[i] == '#')
                        if (isSquare(Pair(index1, index2), input, i - index2)) {
                            result++
                        }
                }
            }
        }
        return result
    }

    fun isRotatedSquare(s: Pair<Int, Int>, map: List<String>, d: Pair<Int, Int>): Boolean {
        try {
            if (
                map[s.first + d.second - s.second][s.second + s.first - d.first] == '#'
                && map[d.first + d.second - s.second][d.second + s.first - d.first] == '#'
            ) {
                return true
            }
        } catch (_: Exception) {
        }
        return false
    }

    fun part2(input: List<String>): Int {
        var result = 0
        input.forEachIndexed { index1, string ->
            string.forEachIndexed { index2, c ->
                for (i in index1..input.lastIndex) {
                    for (ii in index2 + 1..input[i].lastIndex) {
                        if (c == '#' && input[i][ii] == '#')
                            if (isRotatedSquare(Pair(index1, index2), input, Pair(i, ii))) {
                                result++
                            }
                    }
                }
            }
        }
        return result
    }

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
