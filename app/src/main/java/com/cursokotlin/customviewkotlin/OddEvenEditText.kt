package com.cursokotlin.customviewkotlin

import android.content.Context
import android.content.res.ColorStateList
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.content.ContextCompat

/**
 * Camp personalitzat que pinta el fons segons si el número és parell o senar.
 */
class OddEvenEditText : AppCompatEditText {

    constructor(context: Context) : super(context)
    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)
    constructor(context: Context, attrs: AttributeSet, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    init {
        inputType = InputType.TYPE_CLASS_NUMBER // configura el teclat per que la entrada només sigui numèrica

        addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(text: Editable?) {
                if (text.isNullOrEmpty()) return

                val value = text.toString().toLongOrNull() ?: return

                //tria un color, si es parell verd, si es imparell vermell
                val colorRes = if (value % 2L == 0L) R.color.green else R.color.red
                backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(context, colorRes))
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit
        })
    }
}
