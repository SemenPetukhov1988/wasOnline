package ru.netology

fun main() {
agoToText("Семен",259200)
}

fun agoToText(name: String, second: Int) {
    when (second) {
        in 0..60 -> println("$name был(а)только что")
//        Если количество секунд от 61 до 60 * 60 (один час) — вариант «был(а) x минут назад».
        in 61..(60 * 60) -> {
            val minutes = second / 60
            println("$name был(а) $minutes ${pluralMinutes(minutes)}  назад")
        }
//        Если количество секунд от 60 * 60 + 1 до 24 * 60 * 60 (сутки) — вариант «был(а) x часов назад».
        in (60*60) +1..(24*60)*60 -> {
            val hour = second / (60*60)
            println("$name был(а) $hour ${pluralHours(hour)} назад")
        }
//        Если количество секунд от суток до двух — вариант «был(а) вчера».
        in 86401..172800 -> println("$name был(а) вчера ")
//        Если количество секунд от двух суток до трёх — вариант «был(а) позавчера»
        in 172801..259200 -> println("$name был(а) позавчера")
//        Если количество секунд больше трёх суток — вариант «был(а) давно».
        else ->
            println("$name был(а) давно ")
        }

    }
fun pluralMinutes (minutes : Int ) : String {
    return when (minutes) {
        1, 21, 31, 41, 51 ->  "минуту"
        2,3,4, 22, 32, 42, 52 ->  "минуты"
        5,in 6..9, 25, 35, 45, 55 -> "минут"
        11, 12, 13, 14 ->  "минут"
        else -> "минут"
    }
}
fun  pluralHours (hours :Int) : String {
    return when (hours) {
        1, 21 -> "час"
        2, 3, 4, 22, 23, 24 -> "часа"
        in 5..20 -> "часов"
        else -> "часов"
    }
}


