package ad.resume

fun main() {

    fun minForm(time: Int): String {
        when {
            (time % 10 == 1 && time % 100 != 11) -> return "$time минуту"
            (time % 10 in 2..4 && time !in 12..14) -> return "$time минуты"
            (time == 60) -> return "час"
            else -> return "$time минут"
        }
    }

    fun hourForm(time: Int): String {

        when {
            (time == 1 || time == 21) -> return "$time час"
            (time in 2..4 || time in 22..24) -> return "$time часа"
            else -> return "$time часов"
        }
    }

    fun agoToText(time: Int) {

        when (time) {
            in 0..60 -> println("Был(а) только что.")
            in 60..60 * 60 -> {
                val min = time / 60
                println("Был(а) ${minForm(min)} назад.")
            }

            in 60 * 60 + 1..24 * 60 * 60 -> {
                val hour = (time / 60) / 60
                println("Был(а) ${hourForm(hour)} назад.")
            }

            in 24 * 60 * 60 + 1..24 * 60 * 60 * 2 -> println("Был(а) вчера.")
            in 24 * 60 * 60 * 2 + 1..24 * 60 * 60 * 3 -> println("Был(а) позавчера.")
            else -> println("Был(а) давно.")

        }
    }

    var time = readln().toInt()
    agoToText(time)

}


