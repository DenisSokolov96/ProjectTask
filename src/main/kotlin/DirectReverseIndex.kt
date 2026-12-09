
/**
 * Класс обеспечивает логику построения прямого и обратного индекса для пар значений [A], [B].
 */
class DirectReverseIndex<A, B> {
    private val direct = mutableMapOf<A, MutableList<B>>()
    private val reverse = mutableMapOf<B, MutableList<A>>()

    /**
     * Добавить значения [value1], [value2] в прямой и обратный индекс.
     */
    fun put(value1: A, value2: B) {
        direct.computeIfAbsent(value1) { ArrayList() }.add(value2)
        reverse.computeIfAbsent(value2) { ArrayList() }.add(value1)
    }

    /**
     * Получить елементы прямого индекса по ключу [A].
     */
    fun getDirect(key: A): List<B> = direct[key] ?: emptyList()

    /**
     * Получить елементы обратного индекса по ключу [B].
     */
    fun getReverse(key: B): List<A> = reverse[key] ?: emptyList()
}

/**
 * Сформировать построение прямого и обратного индекса для пар значений [A], [B] из элементов последовательности [T].
 */
inline fun <T, A, B> Sequence<T>.toDirectReverseIndex(
    value1Selector: (T) -> A, value2Selector: (T) -> B
): DirectReverseIndex<A, B> {
    val result = DirectReverseIndex<A, B>()
    for (item in this) {
        val value1 = value1Selector(item)
        val value2 = value2Selector(item)
        result.put(value1, value2)
    }
    return result
}