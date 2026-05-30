package com.cursokotlin.customviewkotlin

import android.content.Context
import android.content.res.ColorStateList
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import java.util.regex.Pattern

/**
 * Vista personalitzada que valida un correu electrònic.
 */
class EmailValidatorView(context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs), TextWatcher {

    private val etMail: EditText
    private val tvErrorCode: TextView
    private val successColor: Int
    private val errorColor: Int

    init {
        inflate(context, R.layout.password_validator, this)

        etMail = findViewById(R.id.etMail)
        tvErrorCode = findViewById(R.id.tvErrorCode)

        val attributes = context.obtainStyledAttributes(attrs, R.styleable.MailValidator)
        tvErrorCode.text = attributes.getString(R.styleable.MailValidator_textError).orEmpty()
        errorColor = attributes.getColor(
            R.styleable.MailValidator_underlineErrorColor,
            ContextCompat.getColor(context, R.color.colorAccent)
        )
        successColor = attributes.getColor(
            R.styleable.MailValidator_underlineSuccessColor,
            ContextCompat.getColor(context, R.color.colorAccent)
        )
        attributes.recycle()

        etMail.addTextChangedListener(this)
    }

    override fun afterTextChanged(s: Editable?) = Unit

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        val pattern = Pattern.compile("\\b[\\w.%-]+@[-.\\w]+\\.[A-Za-z]{2,4}\\b")
        val valid = pattern.matcher(s?.toString().orEmpty()).matches()

        if (valid) {
            tvErrorCode.visibility = View.INVISIBLE
            etMail.backgroundTintList = ColorStateList.valueOf(successColor)
        } else {
            tvErrorCode.visibility = View.VISIBLE
            etMail.backgroundTintList = ColorStateList.valueOf(errorColor)
        }
    }
}
