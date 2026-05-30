package com.cursokotlin.customviewkotlin

import android.content.Context
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatEditText

class NumeroQueNoAcabaEn0 : AppCompatEditText {

    private var InternalChange = false

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    init {
        inputType = InputType.TYPE_CLASS_NUMBER

        addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(NumeroEntrat: Editable?) {
                if (InternalChange || NumeroEntrat.isNullOrEmpty()) return

                if (NumeroEntrat.last() == '0') {
                    InternalChange = true
                    NumeroEntrat.delete(NumeroEntrat.length - 1, NumeroEntrat.length)
                    error = context.getString(R.string.error_number_ending_zero)
                    InternalChange = false
                } else {
                    error = null
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit
        })
    }
}
