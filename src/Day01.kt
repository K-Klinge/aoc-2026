import kotlin.collections.forEach

fun main() {

    fun getCounts(input: List<String>): Map<Int, Int> {
        val counter = mutableMapOf<Int, Int>()

        input.forEach {
            counter[it.toInt()] = counter.getOrDefault(it.toInt(), 0) + 1
        }

        return counter.toMap()
    }

    fun calculateResult(sorted: Map<Int, Int>): Int {
        var result = 1;
        for (i in 0 until 3) {
            result *= sorted.keys.elementAt(i)
        }
        return result
    }
    
    fun part1(input: List<String>): Int {
        val counter = getCounts(input)
        val sorted = counter.toList().sortedBy { (_, v) -> -v }.toMap();
        return calculateResult(sorted)
    }

    fun part2(input: List<String>): Int {
        val counter = getCounts(input)
        val sorted = counter.toList().sortedBy { (_, v) -> v }.toMap();
        return calculateResult(sorted)
    }

    val testInput = readInput(day=1, name="test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    val input = readInput(day=1, name="full")
    part1(input).println()
    part2(input).println()
}
