package practice

fun initial(name: String?): Char = name?.trim()?.firstOrNull()?.uppercaseChar() ?: '?'
