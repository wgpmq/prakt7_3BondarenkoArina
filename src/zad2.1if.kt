fun main(){
    try {
        println("введите y: ")
        var ys = readLine()

        if (ys == ""){
            println("вы не ввели число")
            return
        }
        var y = ys!!.toDouble()

        var f = when {
            y > 2 -> y+2
            y < 1 -> y * y + 2 * y + 0.3
            else  -> y * y * y + 2 * y * y + 0.3 * y + 1
        }
            println("функция f(y) = $f")

        } catch (e: Exception) {
            println("введите только числа")
        }
    }
