fun main() {
    fun part1(input: String): Int {
        var distance = 0
        val b = "roygbv"
        var bi = 0
        input.forEach { ch ->
            do {
                distance++
                bi++
                if (bi == 6)
                    bi = 0
            } while (ch != b[bi])
        }
        return distance
    }

    fun getDistance(c:Char): Int {
        var distance = 0
        val b = "roygbv"
        var bi = 0
        do {
            distance++
            bi++
            if (bi == 6)
                bi = 0
        } while (c != b[bi])
        return distance
    }

    fun part2(input: String): Int {
        var l: String = input
        var ns = ""
        while (l.isNotEmpty()){
            val maxIndex  = l.withIndex().maxByOrNull { getDistance(it.value) }?.index
            if (maxIndex != null) {
                ns += l[maxIndex]
                l = l.removeRange(maxIndex, maxIndex + 1)
            }
        }
        return part1(ns)
    }


    val input = readInput("Day02").first()
    part1(input).println()
    part2(input).println()
}
