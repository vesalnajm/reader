package com.vesalnajm.reader.storage

data class Book(
    val id: String,
    val title: String,
)

interface Library {
    fun books(): List<Book>
}

class MemoryLibrary : Library {
    override fun books(): List<Book> = emptyList()
}
