package br.com.fabfdev.myapplication.ui

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class MarginItemDecorator(private val spaceSize: Int): RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        with(outRect) {
            val isEvenElement = parent.getChildAdapterPosition(view) % 2 == 0
            val isOddElement = parent.getChildAdapterPosition(view) % 2 == 1
            top = spaceSize
            when {
                isEvenElement -> {
                    left = spaceSize
                    right = spaceSize / 2
                }
                isOddElement -> {
                    left = spaceSize / 2
                    right = spaceSize
                }
            }
        }
    }

}