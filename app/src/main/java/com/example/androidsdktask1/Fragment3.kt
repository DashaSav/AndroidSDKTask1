package com.example.androidsdktask1

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit

class Fragment3: Fragment(R.layout.fragment3) {
    lateinit var buttonPrev: Button
    lateinit var buttonNext: Button
    lateinit var router: Router

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val activity = requireActivity()

        buttonPrev = activity.findViewById<Button>(R.id.fr3_button1)
        buttonNext = activity.findViewById<Button>(R.id.fr3_button2)
        router = Router(parentFragmentManager)

        buttonNext.setOnClickListener {
            router.replace<Fragment1>()
        }

        buttonPrev.setOnClickListener {
            router.replace<Fragment2>()
        }
    }
}
