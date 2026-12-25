package readings

import java.util.Locale

/** What the text in the box turned out to be. */
sealed interface Entry {
    data class Reading(val value: Double) : Entry
    data class Mistake(val message: String) : Entry
}

fun readEntry(text: String): Entry {
    // Many keyboards offer a comma as the decimal sign.
    val value = text.trim().replace(',', '.').toDoubleOrNull()
    return when {
        text.isBlank() -> Entry.Mistake("Type a number first")
        value == null || !value.isFinite() -> Entry.Mistake("This is not a number")
        else -> Entry.Reading(value)
    }
}

fun Double?.shown(): String = if (this == null) "–" else String.format(Locale.ROOT, "%.3f", this)
