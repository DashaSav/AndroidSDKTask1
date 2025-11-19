package com.example.androidsdktask1

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class Fragment2: Fragment(R.layout.fragment2) {
    lateinit var buttonPrev: Button
    lateinit var buttonNext: Button
    lateinit var router: Router

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val activity = requireActivity()

        buttonPrev = activity.findViewById<Button>(R.id.fr2_button1)
        buttonNext = activity.findViewById<Button>(R.id.fr2_button2)
        router = Router(parentFragmentManager)

        buttonNext.setOnClickListener {
            router.replace<Fragment3>()
        }

        buttonPrev.setOnClickListener {
            router.replace<Fragment1>()
        }
    }
}
