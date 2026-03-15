import java.util.BitSet
import java.util.ArrayDeque

fun main(args: Array<String>) {
    val lines = if (args.isNotEmpty()) {
        java.io.File(args[0]).readLines()
    } else {
        System.`in`.bufferedReader().readLines()
    }
    var idx = 0

    val (S, T) = lines[idx].trim().split(" ").map { it.toInt() }
    idx++

    val stationMap = mutableMapOf<Int, Pair<Int, Int>>()
    val allCargoTypes = mutableSetOf<Int>()

    repeat(S) {
        val (s, cUnload, cLoad) = lines[idx].trim().split(" ").map { it.toInt() }
        idx++
        stationMap[s] = cUnload to cLoad
        allCargoTypes.add(cUnload)
        allCargoTypes.add(cLoad)
    }

    val adj = mutableMapOf<Int, MutableList<Int>>()
    val allStationIds = stationMap.keys.toMutableSet()

    repeat(T) {
        val (sFrom, sTo) = lines[idx].trim().split(" ").map { it.toInt() }
        idx++
        adj.getOrPut(sFrom) { mutableListOf() }.add(sTo)
        allStationIds.add(sFrom)
        allStationIds.add(sTo)
    }

    val s0 = lines[idx].trim().toInt()

    val cargoToIndex = allCargoTypes.sorted().withIndex().associate { (i, c) -> c to i }
    val indexToCargo = cargoToIndex.entries.sortedBy { it.value }.map { it.key }
    val C = cargoToIndex.size

    val reachable = bfsReachable(s0, adj)

    val arrivalCargo = mutableMapOf<Int, BitSet>()
    arrivalCargo[s0] = BitSet(C)

    val worklist = ArrayDeque<Int>()
    worklist.add(s0)

    while (worklist.isNotEmpty()) {
        val u = worklist.removeFirst()
        val (cUnload, cLoad) = stationMap[u] ?: continue

        val departure = arrivalCargo[u]!!.clone() as BitSet
        departure.clear(cargoToIndex[cUnload]!!)
        departure.set(cargoToIndex[cLoad]!!)

        for (v in adj[u] ?: emptyList()) {
            if (!reachable.contains(v)) continue
            val vSet = arrivalCargo.getOrPut(v) { BitSet(C) }
            val oldCard = vSet.cardinality()
            vSet.or(departure)
            if (vSet.cardinality() > oldCard) {
                worklist.add(v)
            }
        }
    }

    val sortedStations = allStationIds.sorted()
    for (stationId in sortedStations) {
        val cargo = arrivalCargo[stationId] ?: BitSet(C)
        val cargoList = (0 until C).filter { cargo.get(it) }.map { indexToCargo[it] }.sorted()
        println("$stationId: ${cargoList.joinToString(" ")}")
    }
}

fun bfsReachable(start: Int, adj: Map<Int, List<Int>>): Set<Int> {
    val reachable = mutableSetOf<Int>()
    val queue = ArrayDeque<Int>()
    queue.add(start)
    reachable.add(start)
    while (queue.isNotEmpty()) {
        val u = queue.removeFirst()
        for (v in adj[u] ?: emptyList()) {
            if (reachable.add(v)) {
                queue.add(v)
            }
        }
    }
    return reachable
}
