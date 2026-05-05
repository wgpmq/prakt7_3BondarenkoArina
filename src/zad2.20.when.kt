import kotlin.math.pow
import kotlin.math.sqrt

fun main(){
    try{
        println("выберите вариант (1,2,3,4): ")
        var vst = readLine()

        if (vst == ""){
            println("выберите число")
            return
        }
        var v = vst!!.toInt()

        println("введите х: ")
        var xst = readLine()

        if (xst == ""){
            println("вы не ввели x")
            return
        }
        var x = xst!!.toDouble()
        var y = when (v){
            1->{
            when {
                x<-1 ->0.0
                x<=1 -> sqrt(1-x*x)
                else -> x -1

            }
        }
            2->{
                when {
                    x<-1 ->0.0
                    x<=0 -> x+1
                    else -> -x +4
                }
            }
            3->{
                when {
                    x<-1 ->0.0
                    x<=0 -> x+1
                    x<=1 -> -x+1
                    x<=3->x-1
                    else -> 1.0
                }
            }
            4->{
                when {
                    x<-1 ->0.0
                    x<=0 -> sqrt(1-(x+1).pow(2))
                    x<=2-> 1.0

                    else -> x -1
                }
            }
        else ->{
            println("введите вариант 1,2,3,4")
            return
        }
        }
        println("y = $y")
    }catch (e: Exception){
        println("введите только числа")
    }
}