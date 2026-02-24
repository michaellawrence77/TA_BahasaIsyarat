package com.ta_bahasaisyarat

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.ta_bahasaisyarat.adapter.GridAdapter
import com.ta_bahasaisyarat.databinding.ActivityAngkaBinding
import com.ta_bahasaisyarat.model.GridItem

class AngkaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAngkaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAngkaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerAngka.layoutManager = GridLayoutManager(this, 3)

        val list = mutableListOf<GridItem>()

        for (i in 0..9) {
            val resName = "angka_$i"
            val resId = resources.getIdentifier(resName, "drawable", packageName)

            if (resId != 0) {
                list.add(
                    GridItem(
                        label = i.toString(),
                        imageResId = resId
                    )
                )
            }
        }

        binding.recyclerAngka.adapter = GridAdapter(list)
    }
}