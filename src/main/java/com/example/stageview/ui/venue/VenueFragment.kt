package com.example.stageview.ui.venue

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.stageview.R
import com.example.stageview.data.model.Venue

class VenueFragment : Fragment() {

    private lateinit var venue: Venue

    companion object {
        fun newInstance(venue: Venue): VenueFragment {
            val fragment = VenueFragment()
            val args = Bundle()
            args.putString("venueId", venue.id)
            args.putString("venueName", venue.name)
            args.putString("venueCity", venue.city)
            args.putStringArrayList("venueSections", ArrayList(venue.sections))
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        venue = Venue(
            id = arguments?.getString("venueId") ?: "",
            name = arguments?.getString("venueName") ?: "",
            city = arguments?.getString("venueCity") ?: "",
            sections = arguments?.getStringArrayList("venueSections") ?: emptyList()
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_venue, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.tvVenueTitle).text = venue.name
        view.findViewById<TextView>(R.id.tvVenueSubtitle).text = venue.city

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerSections)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = SectionAdapter(venue.sections) { section ->
            // 後加
            val fragment = PhotoFragment.newInstance(venue.id, venue.name, section)
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }
    }
}