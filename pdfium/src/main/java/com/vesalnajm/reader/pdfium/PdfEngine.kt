package com.vesalnajm.reader.pdfium

interface PdfEngine {
    val ready: Boolean
}

class UnavailablePdfEngine : PdfEngine {
    override val ready: Boolean = false
}
