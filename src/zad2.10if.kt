fun main(){
    try{
        println("введите длину первого отрезка: ")
        var a1 = readLine()

        println("введите длину второго отрезка: ")
        var bs = readLine()

        println("введите длину третьего отрезка: ")
        var cs = readLine()

        if (a1 == "" || bs == "" || cs == ""){
            println("введите длину отрезка")
            return
        }
        var a = a1!!.toDouble()
        var b = bs!!.toDouble()
        var c = cs!!.toDouble()

        when {
            a <= 0 || b <=0 || c<= 0->{
                println("стороны должны быть положительными")
            }
            a + b <= c || a + c <= b || b+c <= a ->{
                println("треугольник не существует")
            }
            else -> {
                println("треугоьник существует")
                var a2 = a * a
                var b2 = b * b
                var c2 = c * c

                when {
                    a2 + b2 == c2 || a2 + c2 == b2 || b2 + c2 == a2 -> {
                        println("треугольник прямоугоьный")
                    }
                    else -> {
                        println("треугольник не прямоуголный")
                    }
                }
            }
        }
    } catch (e:Exception ){
        println("введите только числа")
    }
}