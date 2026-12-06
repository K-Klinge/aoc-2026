fun main() {

    data class Point(val x: Int, val y: Int)

    fun getTrees(input: List<String>): Set<Point> {
        return buildSet {
            input.forEachIndexed { y, row ->
                row.forEachIndexed { x, cell ->
                    if (cell == '#') {
                        add(Point(x, y))
                    }
                }
            }
        }
    }

    fun getTreePairs(trees: Set<Point>): List<Pair<Point, Point>> {
        return trees.flatMapIndexed  { idx, tree -> trees.drop(idx + 1).map { other -> Pair(tree, other) } }
    }

    fun part1(input: List<String>): Int {
        val trees = getTrees(input)
        val result = getTreePairs(trees)
            .filter { (a, b) -> a.y == b.y }
            .count { (a, b) ->
                val deltaX = b.x - a.x
                Point(a.x, a.y - deltaX) in trees &&
                Point(b.x, b.y - deltaX) in trees
            }
        return result
    }

    fun part2(input: List<String>): Int {
        val trees = getTrees(input)
        val result = getTreePairs(trees)
            .filter { (a, b) -> a.y == b.y || a.x < b.x }
            .count { (a, b) ->
                val deltaX = b.x - a.x
                val deltaY = a.y - b.y
                Point(a.x - deltaY, a.y - deltaX) in trees &&
                Point(b.x - deltaY, b.y - deltaX) in trees
            }
        return result
    }

    val testInput1 = readInput(day=3, name="test1")
    check(part1(testInput1) == 1)

    val testInput2 = readInput(day=3, name="test2")
    check(part1(testInput2) == 2)

    val testInput3 = readInput(day=3, name="test3")
    check(part1(testInput3) == 5)

    val testInput4 = readInput(day=3, name="test4")
    check(part1(testInput4) == 30)

    val input = readInput(day=3, name="full")
    part1(input).println()
    part2(input).println()
}
