package io.kyrenaios.shixian.icons

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import org.json.JSONArray

private const val NOVA = "com.teslacoilsw.launcher"

/** One line of the list: a category heading, or an app's icon with what it shows. */
private class Row(val drawable: Int, val title: String, val detail: String, val text: String?)

/** Explains every icon, by category. */
class HelpActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val list = ListView(this).apply {
            divider = null
            selector = getDrawable(android.R.color.transparent)!!
            clipToPadding = false
            addHeaderView(header(), null, false)
            adapter = Rows(rows())
            setOnApplyWindowInsetsListener { view, insets ->
                val bars = insets.getInsets(WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout())
                view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
                insets
            }
        }
        setContentView(list)
        val light = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS or
            WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
        window.insetsController?.setSystemBarsAppearance(if (resources.configuration.isNightModeActive) 0 else light, light)
    }

    private fun rows(): List<Row> {
        val categories = JSONArray(assets.open("icons.json").bufferedReader().use { it.readText() })
        return categories.objects().flatMap { category ->
            listOf(Row(drawable(category.getString("drawable")), category.getString("name"), category.getString("contents"), null)) +
                category.getJSONArray("icons").objects().map {
                    Row(drawable(it.getString("drawable")), it.getString("app"), it.getString("object"), it.getString("text"))
                }
        }
    }

    private fun JSONArray.objects() = List(length()) { getJSONObject(it) }

    @Suppress("DiscouragedApi") // the names come from the same generator as the drawables
    private fun drawable(name: String) = resources.getIdentifier(name, "drawable", packageName)

    private fun header() = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(20), dp(24), dp(20), dp(8))
        addView(text(32f).apply { setText(R.string.app_name) })
        addView(text(16f).apply { setText(R.string.intro); setPadding(0, dp(8), 0, dp(16)) })
        addView(Button(context).apply {
            setText(R.string.apply)
            isAllCaps = false
            backgroundTintList = getColorStateList(R.color.cinnabar)
            setTextColor(getColor(R.color.ground))
            setOnClickListener { applyInNova() }
        })
    }

    private fun applyInNova() {
        val intent = Intent("$NOVA.APPLY_ICON_THEME").setPackage(NOVA)
            .putExtra("$NOVA.extra.ICON_THEME_TYPE", "GO")
            .putExtra("$NOVA.extra.ICON_THEME_PACKAGE", packageName)
        try {
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, R.string.no_nova, Toast.LENGTH_LONG).show()
        }
    }

    private fun text(size: Float) = TextView(this).apply { textSize = size; setTextColor(getColor(R.color.ink)) }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    private inner class RowView : LinearLayout(this@HelpActivity) {
        private val icon = ImageView(context)
        private val title = text(18f).apply { typeface = Typeface.DEFAULT_BOLD }
        private val detail = text(16f)
        private val body = text(16f).apply { alpha = .8f }

        init {
            addView(icon)
            addView(LinearLayout(context).apply {
                orientation = VERTICAL
                setPadding(dp(18), 0, 0, 0)
                addView(title); addView(detail); addView(body)
            }, LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        }

        fun show(row: Row) {
            val heading = row.text == null
            gravity = if (heading) Gravity.CENTER_VERTICAL else Gravity.TOP
            setPadding(dp(20), dp(if (heading) 36 else 10), dp(20), dp(10))
            icon.layoutParams = LayoutParams(dp(64), dp(64))
            icon.setImageResource(row.drawable)
            title.text = row.title
            title.textSize = if (heading) 24f else 18f
            detail.text = row.detail
            body.text = row.text
            body.visibility = if (heading) View.GONE else View.VISIBLE
        }
    }

    private inner class Rows(private val rows: List<Row>) : BaseAdapter() {
        override fun getCount() = rows.size
        override fun getItem(position: Int) = rows[position]
        override fun getItemId(position: Int) = position.toLong()
        override fun isEnabled(position: Int) = false
        override fun getView(position: Int, old: View?, parent: ViewGroup) =
            (old as? RowView ?: RowView()).apply { show(rows[position]) }
    }
}
