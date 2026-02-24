package com.ta_bahasaisyarat

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ta_bahasaisyarat.adapter.GridAdapter
import com.ta_bahasaisyarat.model.GridItem

class HurufActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_huruf)

        val recycler = findViewById<RecyclerView>(R.id.recyclerHuruf)

        // WAJIB ADA — TANPA INI PASTI CRASH
        recycler.layoutManager = GridLayoutManager(this, 3)

        val list = mutableListOf<GridItem>()

        val hurufList = listOf(
            Pair("A", R.drawable.huruf_a),
            Pair("B", R.drawable.huruf_b),
            Pair("C", R.drawable.huruf_c),
            Pair("D", R.drawable.huruf_d),
            Pair("E", R.drawable.huruf_e),
            Pair("F", R.drawable.huruf_f),
            Pair("G", R.drawable.huruf_g),
            Pair("H", R.drawable.huruf_h),
            Pair("I", R.drawable.huruf_i),
            Pair("J", R.drawable.huruf_j),
            Pair("K", R.drawable.huruf_k),
            Pair("L", R.drawable.huruf_l),
            Pair("M", R.drawable.huruf_m),
            Pair("N", R.drawable.huruf_n),
            Pair("O", R.drawable.huruf_o),
            Pair("P", R.drawable.huruf_p),
            Pair("Q", R.drawable.huruf_q),
            Pair("R", R.drawable.huruf_r),
            Pair("S", R.drawable.huruf_s),
            Pair("T", R.drawable.huruf_t),
            Pair("U", R.drawable.huruf_u),
            Pair("V", R.drawable.huruf_v),
            Pair("W", R.drawable.huruf_w),
            Pair("X", R.drawable.huruf_x),
            Pair("Y", R.drawable.huruf_y),
            Pair("Z", R.drawable.huruf_z)
        )

        for (item in hurufList) {
            list.add(GridItem(item.first, item.second))
        }

        recycler.adapter = GridAdapter(list)
    }
}