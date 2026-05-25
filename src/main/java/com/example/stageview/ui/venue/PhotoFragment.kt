package com.example.stageview.ui.venue

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.stageview.R
import com.example.stageview.data.repository.VenueRepository
import kotlinx.coroutines.launch

class PhotoFragment : Fragment() {

    private val repository = VenueRepository()

    companion object {
        fun newInstance(venueId: String, venueName: String, section: String): PhotoFragment {
            val fragment = PhotoFragment()
            val args = Bundle()
            args.putString("venueId", venueId)
            args.putString("venueName", venueName)
            args.putString("section", section)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_photo, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val venueId = arguments?.getString("venueId") ?: ""
        val venueName = arguments?.getString("venueName") ?: ""
        val section = arguments?.getString("section") ?: ""

        view.findViewById<TextView>(R.id.tvPhotoTitle).text = "$venueName・$section"
        view.findViewById<ImageButton>(R.id.btnBackPhoto).setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerPhotos)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        lifecycleScope.launch {
            val photos = repository.getPhotosBySection(venueId, section)
            if (photos.isEmpty()) {
                Toast.makeText(requireContext(), "這個區域還沒有照片", Toast.LENGTH_SHORT).show()
            } else {
                recyclerView.adapter = PhotoAdapter(photos)
            }
        }
    }
}