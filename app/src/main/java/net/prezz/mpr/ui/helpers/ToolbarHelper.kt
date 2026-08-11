package net.prezz.mpr.ui.helpers

import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.app.NavUtils
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import net.prezz.mpr.R

/**
 * Wires up the shared @layout/view_toolbar as the activity's support action bar. Must be called
 * after setContentView. Pass showUpButton = true for activities that declare a parentActivityName;
 * a custom Toolbar (unlike the framework ActionBar) does not derive the Up affordance from the
 * manifest automatically, so it is enabled and handled explicitly here.
 */
fun AppCompatActivity.setupToolbar(showUpButton: Boolean = false) {
    val container = findViewById<LinearLayout>(R.id.toolbar_container)
    val toolbar = findViewById<Toolbar>(R.id.toolbar)
    setSupportActionBar(toolbar)

    if (showUpButton) {
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener {
            NavUtils.navigateUpFromSameTask(this)
        }
    }

    applyWindowInsets(container)
}

/**
 * Edge-to-edge inset handling shared by every screen: the toolbar's gradient background fills
 * behind the status bar (top inset applied as toolbar padding, which grows the bar) while the
 * screen body stays clear of the side and bottom system bars.
 */
private fun AppCompatActivity.applyWindowInsets(viewGroup: ViewGroup) {
    val content = findViewById<View>(android.R.id.content)
    ViewCompat.setOnApplyWindowInsetsListener(content) { _, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        viewGroup.updatePadding(top = bars.top)
        content.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
        WindowInsetsCompat.CONSUMED
    }
    ViewCompat.requestApplyInsets(content)
}
