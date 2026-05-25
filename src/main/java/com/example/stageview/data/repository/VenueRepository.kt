package com.example.stageview.data.repository

import com.example.stageview.data.model.Venue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import com.example.stageview.data.model.SeatPhoto

class VenueRepository {
    private val db = FirebaseFirestore.getInstance()
    private val venuesCollection = db.collection("venues")

    suspend fun getAllVenues(): List<Venue> {
        return try {
            val snapshot = venuesCollection.get().await()
            snapshot.documents.map { doc ->
                Venue(
                    id = doc.id,
                    name = doc.getString("name") ?: "",
                    city = doc.getString("city") ?: "",
                    sections = doc.get("sections") as? List<String> ?: emptyList()
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getPhotosBySection(venueId: String, section: String): List<SeatPhoto> {
        return try {
            val snapshot = db.collection("photos")
                .whereEqualTo("venueId", venueId)
                .whereEqualTo("section", section)
                .get()
                .await()
            snapshot.documents.map { doc ->
                SeatPhoto(
                    id = doc.id,
                    venueId = doc.getString("venueId") ?: "",
                    section = doc.getString("section") ?: "",
                    row = doc.getString("row") ?: "",
                    imageUrl = doc.getString("imageUrl") ?: "",
                    uploaderId = doc.getString("uploaderId") ?: "",
                    eventName = doc.getString("eventName") ?: "",
                    rating = (doc.getDouble("rating") ?: 0.0).toFloat(),
                    timestamp = doc.getLong("timestamp") ?: 0L
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}