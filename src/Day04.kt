fun main() {

    fun isValidWidth(code: String, width: Int): Boolean {
        val patterns = buildList {
            repeat(width, {
                add(mutableSetOf<Char>())
            })
        }
        for ((i, element) in code.withIndex()) {
            if (element != '?') {
                patterns[i % width].add(element)
            }
        }

        for (pattern in patterns) {
            if (pattern.size > 1) {
                return false
            }
        }
        return true
    }

    fun part1(input: List<String>): Int {
        val result = input.sumOf { code ->
            (1..code.length).first { isValidWidth(code, width = it)}
        }
        return result
    }

    fun part2(input: List<String>): Int {
        val input = listOf<String>(input.joinToString(""))
        return part1(input)
    }

    val testInput1 = readInput(day=4, name="test1")
    check(part1(testInput1) == 16)

    val testInput2 = readInput(day=4, name="test2")
    check(part2(testInput2) == 16)

    val input = readInput(day=4, name="full")
    part1(input).println()
    part2(input).println()
}
