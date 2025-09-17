import kotlin.math.sqrt
import kotlin.math.pow
import kotlin.math.abs

fun main() {
    while (true) {
        println(
            """
            \nЛабораторная 0 — меню:
            1) Сумма первой и последней цифры (2 способа)
            2) Ввод чисел до 0: количество, сумма, среднее
            3) Игра "Угадай число"
            4) Первые n простых чисел
            5) Массив: элементы больше соседей; произведение, min/max (разные способы)
            6) Квадратное уравнение: функции sqr, discriminant, rootsNumber, quadraticRoot
            7) Класс с массивом: сумма положительных, произведение, среднее
            8) Класс Vector (3D): длина, скалярное произведение (infix, operator, функция)
            9) Иерархия Vehicle (лодка, самолёт, танк)
            0) Выход
        """.trimIndent()
        )
        print("Выберите пункт: ")
        when (readln().trim()) {
            "1" -> task1()
            "2" -> task2()
            "3" -> task3()
            "4" -> task4()
            "5" -> task5()
            "6" -> task6()
            "7" -> task7()
            "8" -> task8()
            "9" -> task9()
            "0" -> return
            else -> println("Неверный пункт. Повторите ввод.")
        }
    }
}

// 1) Сумма первой и последней цифры положительного целого (два способа)
private fun task1() {
    print("Введите целое положительное число: ")
    val s = readln().trim()

    // Способ 1: через число и операции % и /
    val n = s.toInt()
    val last = n % 10
    var first = n
    while (first >= 10) first /= 10
    val sum1 = first + last

    // Способ 2: через first()/last() строки
    val firstChar = s.first()
    val lastChar = s.last()
    val sum2 = (firstChar - '0') + (lastChar - '0')

    println("Способ 1 (через % и /): $sum1")
    println("Способ 2 (через first()/last()): $sum2")
}

// 2) Ввод чисел до 0: количество, сумма, среднее
private fun task2() {
    println("Вводите числа по одному. 0 — завершить.")
    var count = 0
    var sum = 0L
    while (true) {
        val v = readln().trim().toLong()
        if (v == 0L) break
        sum += v
        count++
    }
    val avg = if (count > 0) sum.toDouble() / count else 0.0
    println("Количество: $count, Сумма: $sum, Среднее: $avg")
}

// 3) Игра "Угадай число" (0..10)
private fun task3() {
    val A = (0..10).random()
    println("Я загадал число от 0 до 10. Попробуйте угадать!")
    while (true) {
        val b = readln().trim().toInt()
        when {
            b > A -> println("Много")
            b < A -> println("Мало")
            else -> { println("Угадал! Число было: $A"); break }
        }
    }
}

// 4) Печать первых n простых чисел начиная с 2
private fun task4() {
    print("Введите n (кол-во простых): ")
    val n = readln().trim().toInt()
    var found = 0
    var x = 2
    while (found < n) {
        if (isPrime(x)) {
            found++
            val postfix = when (found % 10) {
                1 -> if (found % 100 == 11) "-е" else "-ое"
                2,3,4 -> if (found in 12..14) "-е" else "-ое"
                else -> "-е"
            }
            println("${found}${postfix} число: $x")
        }
        x++
    }
}

private fun isPrime(x: Int): Boolean {
    if (x < 2) return false
    if (x == 2 || x == 3) return true
    if (x % 2 == 0 || x % 3 == 0) return false
    var i = 5
    while (i * i <= x) {
        if (x % i == 0 || x % (i + 2) == 0) return false
        i += 6
    }
    return true
}

// 5) Работа с массивом: вывод элементов больше соседей; произведение, min/max (разными способами)
private fun task5() {
    print("Введите длину массива: ")
    val n = readln().trim().toInt()
    val arr = IntArray(n)
    println("Введите $n целых чисел:")
    for (i in 0 until n) arr[i] = readln().trim().toInt()

    // Элементы, которые больше соседей — for
    println("\n> Больше соседей (for):")
    for (i in 1 until n - 1) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) println("i=$i -> ${arr[i]}")
    }

    // while
    println("> Больше соседей (while):")
    var i = 1
    while (i <= n - 2) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) println("i=$i -> ${arr[i]}")
        i++
    }

    // forEachIndexed
    println("> Больше соседей (forEachIndexed):")
    arr.forEachIndexed { idx, v ->
        if (idx in 1..(n - 2) && v > arr[idx - 1] && v > arr[idx + 1]) println("i=$idx -> $v")
    }

    // Произведение, min, max — разными способами
    // for
    var prodFor = 1L
    var minFor = if (n > 0) arr[0] else 0
    var maxFor = if (n > 0) arr[0] else 0
    for (v in arr) {
        prodFor *= v
        if (v < minFor) minFor = v
        if (v > maxFor) maxFor = v
    }
    println("\nfor: product=$prodFor, min=$minFor, max=$maxFor")

    // while
    var prodWhile = 1L
    var minWhile = if (n > 0) arr[0] else 0
    var maxWhile = if (n > 0) arr[0] else 0
    i = 0
    while (i < n) {
        val v = arr[i]
        prodWhile *= v
        if (v < minWhile) minWhile = v
        if (v > maxWhile) maxWhile = v
        i++
    }
    println("while: product=$prodWhile, min=$minWhile, max=$maxWhile")

    // forEach
    var prodEach = 1L
    var minEach = if (n > 0) arr[0] else 0
    var maxEach = if (n > 0) arr[0] else 0
    arr.forEach { v ->
        prodEach *= v
        if (v < minEach) minEach = v
        if (v > maxEach) maxEach = v
    }
    println("forEach: product=$prodEach, min=$minEach, max=$maxEach")

    // reduce()
    val prodReduce = if (n > 0) arr.map { it.toLong() }.reduce { acc, v -> acc * v } else 0L
    println("reduce(): product=$prodReduce")

    // min()/max() — в стандартной библиотеке Kotlin для коллекций используются minOrNull()/maxOrNull()
    val minStd = arr.minOrNull()
    val maxStd = arr.maxOrNull()
    println("minOrNull()/maxOrNull(): min=$minStd, max=$maxStd")
}

// 6) Квадратное уравнение: функции sqr, discriminant, rootsNumber, quadraticRoot
private fun task6() {
    print("Введите коэффициенты a b c через пробел: ")
    val (a, b, c) = readln().trim().split(" ").map { it.toDouble() }
    println("sqr(b) = ${sqr(b)}")
    val d = discriminant(a, b, c)
    println("D = $d")
    println("Количество корней (when): ${rootsNumber(a, b, c)}")
    quadraticRoot(a, b, c)
}

fun sqr(n: Double): Double = n * n

fun discriminant(a: Double, b: Double, c: Double): Double = sqr(b) - 4 * a * c

fun rootsNumber(a: Double, b: Double, c: Double): Int {
    val d = discriminant(a, b, c)
    return when {
        d > 0.0 -> 2
        abs(d) < 1e-12 -> 1
        else -> 0
    }
}

fun quadraticRoot(a: Double, b: Double, c: Double) {
    if (abs(a) < 1e-12) {
        // Не квадратное уравнение: bx + c = 0
        if (abs(b) < 1e-12) {
            println(if (abs(c) < 1e-12) "Бесконечно много решений" else "Решений нет")
        } else {
            val x = -c / b
            println("Линейное уравнение: x = $x")
        }
        return
    }
    val d = discriminant(a, b, c)
    when {
        d > 0 -> {
            val x1 = (-b + sqrt(d)) / (2 * a)
            val x2 = (-b - sqrt(d)) / (2 * a)
            println("Два корня: x1=$x1, x2=$x2")
        }
        abs(d) < 1e-12 -> {
            val x = -b / (2 * a)
            println("Один корень: x=$x")
        }
        else -> println("Действительных корней нет")
    }
}

// 7) Класс, содержащий массив: сумма положительных, произведение, среднее
class ArrayStats(private val data: IntArray) {
    fun sumPositive(): Long = data.filter { it > 0 }.map { it.toLong() }.sum()
    fun product(): Long = if (data.isEmpty()) 0 else data.map { it.toLong() }.reduce { acc, v -> acc * v }
    fun average(): Double = if (data.isEmpty()) 0.0 else data.average()
}

private fun task7() {
    print("Введите длину массива: ")
    val n = readln().trim().toInt()
    val arr = IntArray(n)
    println("Введите $n целых чисел:")
    for (i in 0 until n) arr[i] = readln().trim().toInt()
    val stats = ArrayStats(arr)
    println("Сумма положительных: ${stats.sumPositive()}")
    println("Произведение: ${stats.product()}")
    println("Среднее: ${stats.average()}")
}

// 8) Vector в 3D: длина, скалярное произведение (infix, operator *), плюс внешняя функция
class Vector(val x: Double, val y: Double, val z: Double) {
    fun length(): Double = sqrt(x * x + y * y + z * z)

    infix fun dot(other: Vector): Double = x * other.x + y * other.y + z * other.z

    // Операторная запись: v1 * v2
    operator fun times(other: Vector): Double = this dot other

    override fun toString(): String = "Vector($x, $y, $z)"
}

// Внешняя функция скалярного произведения
fun dot(v1: Vector, v2: Vector): Double = v1 dot v2

private fun task8() {
    val v1 = Vector(1.0, 2.0, 3.0)
    val v2 = Vector(3.0, 2.0, 1.0)
    println("v1=$v1, |v1|=${v1.length()}")
    println("v2=$v2, |v2|=${v2.length()}")
    println("infix: v1 dot v2 = ${v1 dot v2}")
    println("operator: v1 * v2 = ${v1 * v2}")
    println("function: dot(v1,v2) = ${dot(v1, v2)}")
}

// 9) Иерархия Vehicle: базовый класс + Boat, Plane, Tank
open class Vehicle(open var speed: Int = 0, open var name: String = "Транспорт") {
    open fun start() { println("$name начал движение со скоростью $speed км/ч") }
    open fun stop() { println("$name остановился") }
}

class Boat(override var speed: Int = 25, override var name: String = "Лодка") : Vehicle(speed, name) {
    override fun start() { println("$name пошла по воде со скоростью $speed км/ч") }
    override fun stop() { println("$name причалила и остановилась") }
}

class Plane(override var speed: Int = 600, override var name: String = "Самолёт") : Vehicle(speed, name) {
    override fun start() { println("$name взлетел со скоростью $speed км/ч") }
    override fun stop() { println("$name приземлился и остановился") }
}

class Tank(override var speed: Int = 50, override var name: String = "Танк") : Vehicle(speed, name) {
    override fun start() { println("$name тронулся со скоростью $speed км/ч") }
    override fun stop() { println("$name остановился, башня на месте") }
}

private fun task9() {
    val boat = Boat()
    val plane = Plane()
    val tank = Tank()

    listOf(boat, plane, tank).forEach { v ->
        v.start()
        v.stop()
    }
}
