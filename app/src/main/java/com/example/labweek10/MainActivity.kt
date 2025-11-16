package com.example.labweek10

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.labweek10.viewmodels.TotalViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: TotalViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prepareViewModel()
    }

    private fun updateText(total: Int) {
        findViewById<TextView>(R.id.text_total).text =
            getString(R.string.text_total, total)
    }

    private fun prepareViewModel() {
        updateText(viewModel.total)

        findViewById<Button>(R.id.button_increment).setOnClickListener {
            viewModel.incrementTotal()
            updateText(viewModel.total)
        }
    }
}
