import kotlin.math.abs

fun main() {
    try {
        println("введите первое число: ")
        var One = readLine()

        if (One == "" ){
            println("вы не ввели числа")
            return
        }
        var a = One!!.toDouble()

        println("введите второе число: ")
        var Two = readLine()

        if (Two == "" ){
            println("вы не ввели числа")
            return
        }
        var b = Two!!.toDouble()

        var kvadrat = (a * a + b * b) / 2
        var modul = (abs(a) + abs(b)) / 2

        println("среднее арифметическое квадратов: $kvadrat")
        println("среднее арифметическое модулей: $modul")

    } catch (e: Exception ){
        println("введите только числа")
    }
}