package practice

/**
 * Lesson 14. Like map, but all elements are handled at the same time.
 * Useful: coroutineScope, async, awaitAll.
 */
suspend fun <A, B> List<A>.mapTogether(transform: suspend (A) -> B): List<B> = TODO("lesson 14")
