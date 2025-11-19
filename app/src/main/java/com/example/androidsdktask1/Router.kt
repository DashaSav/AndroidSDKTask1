package com.example.androidsdktask1

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.add
import androidx.fragment.app.commit
import androidx.fragment.app.replace

class Router(val fragmentManager: FragmentManager) {

    inline fun <reified F : Fragment> add() {
        fragmentManager.commit {
            add<F>(R.id.fragment_container_view)
            setReorderingAllowed(true)
            addToBackStack(null)
        }
    }

    inline fun <reified F : Fragment> replace() {
        fragmentManager.commit {
            replace<F>(R.id.fragment_container_view)
            setReorderingAllowed(true)
            addToBackStack(null)
        }
    }
}
