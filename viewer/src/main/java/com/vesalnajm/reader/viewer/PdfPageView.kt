package com.vesalnajm.reader.viewer

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View

/**
 * The page surface. Tiles will be drawn here. Until the engine exists it shows one blank sheet.
 */
class PdfPageView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : View(context, attrs) {

    private val desk = Paint(Paint.ANTI_ALIAS_FLAG)
    private val page = Paint(Paint.ANTI_ALIAS_FLAG)
    private val sheet = RectF()

    var night: Boolean = false
        set(value) {
            if (field == value) return
            field = value
            applyColors()
            invalidate()
        }

    init {
        applyColors()
    }

    private fun applyColors() {
        if (night) {
            desk.color = Color.parseColor("#12110F")
            page.color = Color.parseColor("#1C1B19")
        } else {
            desk.color = Color.parseColor("#E7E2D8")
            page.color = Color.parseColor("#FFFDF8")
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), desk)
        val insetX = width * 0.07f
        val insetY = height * 0.04f
        sheet.set(insetX, insetY, width - insetX, height - insetY)
        canvas.drawRoundRect(sheet, 8f * resources.displayMetrics.density, 8f * resources.displayMetrics.density, page)
    }
}
