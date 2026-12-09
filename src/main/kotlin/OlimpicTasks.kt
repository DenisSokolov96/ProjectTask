import java.util.*
import kotlin.math.abs

fun main() {
    //taskA()
    //taskB()
    //taskC()
    //taskCRec()
    //taskD()
    //taskE()
    //taskF()
    //taskG()
    //taskH()
    taskI()
}

/**
 * Задча A
 */
private fun taskA() {
    val str = readln()
    var k = 0
    for (i in 0 until str.length) {
        if (str[i] == '(') k+=1
        else k-=1
        if (k<0) break
    }
    print(if (k==0) "YES" else "NO")
}

/**
 * Задча B на теорию чисел (задачу Фробениуса о монетах или периодичность)
 */
private fun taskB() {
    val scanner = Scanner(System.`in`)
    val k = scanner.nextLong()
    val m = scanner.nextLong()
    val d = nod(k, m)
    print(2*(k/d*m)-k-m)
}

fun nod(a: Long, b: Long): Long {
    var x = a
    var y = b
    while (y !=0L) {
        val temp = x % y
        x = y
        y = temp
    }
    return x
}

/**
 * Задча C динамическое программирование
 */
private fun taskC() {
    val n = readln().toInt()
    val packages = readln().trim().split(" ").map { it.toLong() }
    val dp = Array(n) { j -> LongArray(n) { i -> if (i == j) packages[i] else 0 } }
    for (l in (n-2) downTo 0) {
        for (r in (l+1) until n) {
            dp[l][r] = maxOf(packages[l] - dp[l+1][r], packages[r] - dp[l][r-1])
        }
    }
    println((packages.sum() + dp[0][n-1]) / 2)
}

/**
 * Задча C через рекурсию
 */
private fun taskCRec() {
    val n = readln().toInt()
    val packages = readln().trim().split(" ").map { it.toLong() }
    val dp = Array(n) { arrayOfNulls<Long>(n) }
    val res = solver(0, n-1, dp, packages)
    println((packages.sum() + res) / 2)
}

private fun solver(l: Int, r: Int, dp: Array<Array<Long?>>, packages: List<Long>): Long {
    if (l == r) return packages[l]
    if (dp[l][r] != null) dp[l][r]
    val s1 = packages[l] - solver(l+1, r, dp, packages)
    val s2 = packages[r] - solver(l, r-1, dp, packages)
    dp[l][r] = maxOf(s1, s2)
    return dp[l][r]!!
}

/**
 * Задача D указать расположение точки относительно прямоугольника
 */
private fun taskD() {
    val n = readln().toInt()
    val crd = Array(n) {
        val (x, y) = readln().trim().split(" ").map { it.toLong() }
        longArrayOf(x, y)
    }
    val (x, y) = readln().trim().split(" ").map { it.toLong() }
    for (i in 0..<n) {
        if (crd[i][0] == x && crd[i][1] == y) {
            print(4)
            return
        }
    }
    var hasPos = false
    var hasNeg = false
    for (i in 0..<n) {
        val next = (i + 1) % n
        val x1 = crd[i][0]
        val y1 = crd[i][1]
        val x2 = crd[next][0]
        val y2 = crd[next][1]
        val d = (x2-x1)*(y-y1)-(y2-y1)*(x-x1)
        if (d == 0L) {
            if (x in minOf(x1,x2)..maxOf(x1, x2) && y in minOf(y1, y2)..maxOf(y1, y2)) print(3)
            else print(2)
            return
        }
        if (d > 0) hasPos = true
        else hasNeg = true
    }
    print(if (hasPos && hasNeg) 2 else 1)
}

/**
 * Задча E, классный журнал, выставление оценок в лицее
 */
private fun taskE() {
    val n = readln().toInt()
    val grades = readln().trim().split(" ").map { it.toInt() }
    val gradesInLyceum: MutableList<Int> = mutableListOf()
    var count_2_2 = 0
    var count_2_6 = 0
    var count_2_podarok = 0
    var count_2_cashBack = 0
    var count_5 = 0
    var bonus = 0
    for (i in 0..<n) {
        val num = grades[i]
        if (num == 2) {
            count_5 = 0
            count_2_2 += 1
            count_2_6 += 1
            gradesInLyceum.add(2)
            if (count_2_2 % 2 == 0) {
                if (bonus > 0) {
                    bonus -= 1
                } else {
                    count_2_podarok += 1
                    count_2_6 += 1
                    gradesInLyceum.add(2)
                }
                count_2_2 = 0
            }
            if (count_2_6 > 5) {
                count_2_cashBack += 1
                count_2_6 = 1
                gradesInLyceum.add(2)
            }
        } else if (num == 5) {
            count_2_2 = 0
            count_2_6 = 0
            count_5 += 1
            gradesInLyceum.add(5)
            if (count_5 % 3 == 0) {
                bonus += 1
            }
        } else {
            count_2_2 = 0
            count_2_6 = 0
            count_5 = 0
            gradesInLyceum.add(num)
        }
    }
    println("${gradesInLyceum.count { it == 2 }} $count_2_podarok $count_2_cashBack")
}

/**
 * Задча F, Алиса хочет зайти во все двери с помощью булок изменяющих рост
 */
private fun taskF() {
    val n = readln().toInt()
    val (h, price_up, price_down) = readln().trim().split(" ").map { it.toLong() }
    val doors =  readln().trim().split(" ").map { it.toInt() }
    val minDoor = doors.min()
    val maxDoor = doors.max()
    if (h >= maxDoor) {
        println((h-minDoor)*price_down)
        return
    }
    if (h <= minDoor) {
        println((maxDoor-h)*price_up)
        return
    }
    val s1 = (maxDoor - h)*price_up + (maxDoor-minDoor)*price_down
    val s2 = (h - minDoor) * price_down + (maxDoor - minDoor) * price_up
    println(minOf(s1, s2))
}

/**
 * Задча G, найти все пары блюд которые в сумме калорий дают больше заданного значения m
 */
private fun taskG() {
    val (n, m) = readln().split(" ").map { it.toLong() }
    val dishes = quickSort(readln().split(" ").map { it.toLong() })
    print(dishes)
    var countDishes = 0L
    for (i in 0..<n.toInt() - 1) {
        val res = binarySearch(m, dishes[i], i + 1, n.toInt() - 1, dishes)
        countDishes += res
    }
    print(countDishes)
}

private fun binarySearch(m: Long, dish: Long, l: Int, r: Int, dishes: List<Long>): Int {
    if (l > r) return 0
    val d = (l + (r - l) / 2)
    val s = dish + dishes[d]
    if ((d == l || d == r) && s >= m) return dishes.size - d
    if (s >= m) return binarySearch(m, dish, l, d, dishes)
    return binarySearch(m, dish, d + 1, r, dishes)
}

private fun quickSort(l: List<Long>): List<Long>  {
    val size = l.size
    if (size <= 1) return l
    val pivot = l[size / 2]
    val listPred = mutableListOf<Long>()
    val listPivot = mutableListOf<Long>()
    val listPost = mutableListOf<Long>()
    for (el in l) {
        if (el > pivot) listPost.add(el)
        else if (el < pivot) listPred.add(el)
        else listPivot.add(el)
    }
    return quickSort(listPred) + listPivot + quickSort(listPost)
}

/**
 * Задча H, Распределить числа по трем группам с минимальной разницей между группами
 * Быстрая сортировка, жадный алгоритм для заполнения групп, метод ветвей и границ
 */
private fun taskH() {
    val n = readln().toInt()
    val st = quickSortDesc(readln().split(" ").map { it.toInt() }).subList(0, n)
    val allBestSolution = greedyAlgorithms(n, st)
    val s1 = allBestSolution[0].sum()
    val s2 = allBestSolution[1].sum()
    val s3 = allBestSolution[2].sum()
    val bestDiff = abs(s1-s2) + abs(s1-s3) + abs(s2-s3)
    val bestSolution = BestSolution(
        n, bestDiff, mutableSetOf(allBestSolution), mutableListOf(), mutableListOf(), mutableListOf(), st
    )
    searchBestVar(bestSolution, 0, 0, 0, 0)
    val comparator = compareBy<List<List<Int>>> { it[0].size }
        .thenBy { it[1].size }
        .thenBy { it[2].size }
    val res = bestSolution.variants.asSequence()
        .sortedWith(comparator)
        .map { variable -> variable.asSequence().map { it.size }.toList() }
        .distinct()
        .map { "${it[0]} ${it[1]} ${it[2]}" }
        .toList()
    println(bestSolution.bestDiff)
    println(res.size)
    res.forEach { println(it) }
}

data class BestSolution(
    val n: Int,
    var bestDiff: Int,
    val variants: MutableSet<List<List<Int>>>,
    val g1: MutableList<Int>,
    val g2: MutableList<Int>,
    val g3: MutableList<Int>,
    val st: List<Int>
)

private fun quickSortDesc(l: List<Int>): List<Int>  {
    val size = l.size
    if (size <= 1) return l
    val pivot = l[size / 2]
    val listPrev = mutableListOf<Int>()
    val listPivot = mutableListOf<Int>()
    val listPost = mutableListOf<Int>()
    for (el in l) {
        if (el < pivot) listPost.add(el)
        else if (el > pivot) listPrev.add(el)
        else listPivot.add(el)
    }
    return quickSortDesc(listPrev) + listPivot + quickSortDesc(listPost)
}

private fun greedyAlgorithms(n: Int, st: List<Int>): MutableList<MutableList<Int>> {
    val g1 = mutableListOf<Int>()
    val g2 = mutableListOf<Int>()
    val g3 = mutableListOf<Int>()
    for (i in 0..<n) {
        val s1 = g1.sum()
        val s2 = g2.sum()
        val s3 = g3.sum()
        if (s1 <= s2 && s1 <= s3 ) {
            g1.add(st[i])
            continue
        }
        if (s2 < s1 && s2 <= s3 ) {
            g2.add(st[i])
            continue
        }
        g3.add(st[i])
    }
    return mutableListOf(g1, g2, g3)
}

private fun searchBestVar(bestSol: BestSolution, index: Int, s1: Int, s2: Int, s3: Int) {
    if (index == bestSol.n) {
        val dif = abs(s1-s2) + abs(s1-s3) + abs(s2-s3)
        if (dif > bestSol.bestDiff) return
        if (dif == bestSol.bestDiff) {
            bestSol.variants.add(
                listOf(bestSol.g1.toMutableList(), bestSol.g2.toMutableList(), bestSol.g3.toMutableList())
            )
            return
        }
        bestSol.bestDiff = dif
        bestSol.variants.clear()
        bestSol.variants.add(
            listOf(bestSol.g1.toMutableList(), bestSol.g2.toMutableList(), bestSol.g3.toMutableList())
        )
        return
    }
    val cur = bestSol.st[index]
    bestSol.g1.add(cur)
    searchBestVar(bestSol, index + 1, s1 + cur, s2, s3)
    bestSol.g1.removeLast()
    bestSol.g2.add(cur)
    searchBestVar(bestSol, index + 1, s1, s2 + cur, s3)
    bestSol.g2.removeLast()
    bestSol.g3.add(cur)
    searchBestVar(bestSol, index + 1, s1, s2, s3 + cur)
    bestSol.g3.removeLast()
}

/**
 * Задча I, определить минимальное время за которое человек может попать с этажа S на этаж F
 */
private fun taskI() {
    val (N, K, S, F) = readln().split(" ").map { it.toInt() }
    val (t, U, D, Ts) = readln().split(" ").map { it.toLong() }
    val adj = Array(N+1) { mutableListOf<LiftEdge>() }
    for (i in 1..K) {
        val stops = readln().split(" ").map { it.toInt() }.drop(1)
        val m = stops.size
        if (m < 2) continue
        val period = 2L * (stops[m-1] - stops[0]) * t + 2L * (m - 1) * Ts
        for (j in 0 until m - 1) {
            val u = stops[j]
            val v = stops[j+1]
            val delta = (v - u).toLong() * t
            if (j == 0) {
                adj[u].add(LiftEdge(v, 0L, period, delta, isFirstUp = true))
            } else {
                val tArr = (u - stops[0]).toLong() * t + (j-1).toLong() * Ts
                val tDep = tArr + Ts
                adj[u].add(LiftEdge(v, tDep, period, delta, isFirstUp = false))
            }
        }
        for (j in m-1 downTo 1) {
            val u = stops[j]
            val v = stops[j-1]
            val delta = (u - v).toLong() * t
            val tDep = (stops[m-1] - stops[0]).toLong() * t + (m-1).toLong() * Ts + (stops[m-1] - u).toLong() * t +
                    (m - 1 - j).toLong() * Ts
            adj[u].add(LiftEdge(v, tDep, period, delta, isFirstUp = false))
        }
    }
    val dist = LongArray(N + 1) { Long.MAX_VALUE }
    dist[S] = 0L
    val pq = PriorityQueue<Pair<Long, Int>>( compareBy { it.first })
    pq.add(0L to S)
    while (pq.isNotEmpty()) {
        val (curT, u) = pq.poll()
        if (curT > dist[u]) continue
        if (u == F) break
        // пешком вверх
        if (u + 1 <= N && curT + U < dist[u+1]) {
            dist[u+1] = curT + U
            pq.add(dist[u+1] to (u + 1))
        }
        // пешком вниз
        if (u - 1 >= 1 && curT + D < dist[u - 1]) {
            dist[u - 1] = curT + D
            pq.add(dist[u - 1] to (u - 1))
        }
        // на лифтах
        for (edge in adj[u]) {
            val realDep = if (edge.isFirstUp) {
                if (curT == 0L) 0L
                else {
                    val k = (curT - edge.period + edge.period - 1) / edge.period
                    maxOf(1L, k) * edge.period
                }
            } else {
                if (curT <= edge.tDep) edge.tDep
                else {
                    val k = (curT - edge.tDep + edge.period - 1) / edge.period
                    edge.tDep + k * edge.period
                }
            }
            val arrTime = realDep + edge.travelTime
            if (arrTime < dist[edge.to]) {
                dist[edge.to] = arrTime
                pq.add(arrTime to edge.to)
            }
        }
    }
    println(dist[F])
}

data class LiftEdge(val to: Int, val tDep: Long, val period: Long, val travelTime: Long, val isFirstUp: Boolean)