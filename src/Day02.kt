fun main() {

    val waypoints = "roygbv"
    val offsets: Map<Char, Array<Int>> = mapOf(
        'r' to arrayOf(6, 1, 2, 3, 4, 5),
        'o' to arrayOf(5, 6, 1, 2, 3, 4),
        'y' to arrayOf(4, 5, 6, 1, 2, 3),
        'g' to arrayOf(3, 4, 5, 6, 1, 2),
        'b' to arrayOf(2, 3, 4, 5, 6, 1),
        'v' to arrayOf(1, 2, 3, 4, 5, 6),
    )


    fun part1(input: List<String>): Int {
        val input = "r${input[0]}"

        var result = 0
        for (i in 1..<input.length) {
            val prev = input[i - 1];
            val next = input[i]

            val distanceVec = offsets.getValue(prev)
            result += distanceVec[waypoints.indexOf(next)]
        }

        return result
    }

    fun getWaypointCounts(program: String): MutableMap<Char, Int> {
        val counter = mutableMapOf<Char, Int>()
        program.forEach { c -> counter[c] = counter.getOrDefault(c, 0) + 1}
        return counter
    }

    fun getFarthestWaypoint(availableWaypoints: MutableMap<Char, Int>, distanceVec: Array<Int>): Char {

        var farthestDistance = 0
        var farthestWaypoint: Char? = null
        for (waypoint in availableWaypoints.keys) {
            if (distanceVec[waypoints.indexOf(waypoint)] > farthestDistance) {
                farthestWaypoint = waypoint
                farthestDistance = distanceVec[waypoints.indexOf(waypoint)]
            }
        }

        return farthestWaypoint!!
    }

    fun part2(input: List<String>): Int {
        val input = input[0]
        var availableWaypoints = getWaypointCounts(input);

        var result = 0
        var prev = 'r'
        while (availableWaypoints.isNotEmpty()) {

            val distanceVec = offsets.getValue(prev)
            val next = getFarthestWaypoint(availableWaypoints, distanceVec)

            result += distanceVec[waypoints.indexOf(next)]
            prev = next

            availableWaypoints[next] = availableWaypoints.getValue(next) - 1
            availableWaypoints = availableWaypoints.filterValues { it != 0 }.toMutableMap()
        }

        return result
    }

    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)

    val input = readInput(day=2, name="full")
    part1(input).println()
    part2(input).println()
}
