package com.example.stageview.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.stageview.R
import com.example.stageview.data.repository.VenueRepository
import kotlinx.coroutines.launch

import com.example.stageview.ui.venue.VenueFragment //新增

class HomeFragment : Fragment() {

    private val repository = VenueRepository()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerVenues)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        lifecycleScope.launch {
            val venues = repository.getAllVenues()
            if (venues.isEmpty()) {
                Toast.makeText(requireContext(), "沒有場館資料", Toast.LENGTH_SHORT).show()
            } else {
                //recyclerView.adapter = VenueAdapter(venues)

                recyclerView.adapter = VenueAdapter(venues) { venue ->
                    val fragment = VenueFragment.newInstance(venue)
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, fragment)
                        .addToBackStack(null)
                        .commit()
                }
            }
        }
    }
}