fun main(){
    try{
        println("введите R1: ")
        var r1 = readLine()!!.toDouble()

        println("введите R2: ")
        var r2 = readLine()!!.toDouble()

        println("введите R3: ")
        var r3 = readLine()!!.toDouble()

        if ( r1 == 0.0 || r2 == 0.0 || r3 == 0.0 ){
            println("сопротивление не может быть 0")
            return
        }
        var r = 1 / (1 / r1 + 1 / r2 + 1 / r3)
        println("сопротивление соединения: $r")
    } catch (e: Exception){
        println("введите только числа")
    }
}