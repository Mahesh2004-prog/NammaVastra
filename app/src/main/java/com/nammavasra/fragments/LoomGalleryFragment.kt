package com.nammavasra.fragments

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import coil.load
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.nammavasra.R
import com.nammavasra.adapters.SareeAdapter
import com.nammavasra.databinding.FragmentLoomGalleryBinding
import com.nammavasra.models.Saree
import java.util.Locale
import java.util.UUID

class LoomGalleryFragment : Fragment() {
    private var _binding: FragmentLoomGalleryBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var sareeAdapter: SareeAdapter
    private val allSarees = mutableListOf<Saree>()
    private val db = FirebaseFirestore.getInstance()
    
    private var selectedImageUri: Uri? = null
    private var previewImageView: ImageView? = null

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            previewImageView?.visibility = View.VISIBLE
            previewImageView?.load(it)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoomGalleryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupSearch()
        listenToSarees()
        
        binding.btnUpload.setOnClickListener {
            showAddSareeDialog()
        }
    }

    private fun listenToSarees() {
        db.collection("sarees")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshots, e ->
                if (e != null) {
                    Toast.makeText(context, "Error loading sarees", Toast.LENGTH_SHORT).show()
                    return@addSnapshotListener
                }
                
                val sarees = mutableListOf<Saree>()
                snapshots?.forEach { doc ->
                    val saree = Saree(
                        id = doc.id,
                        name = doc.getString("name") ?: "",
                        price = doc.getDouble("price") ?: 0.0,
                        imageUrl = doc.getString("imageUrl") ?: "",
                        weaverName = doc.getString("weaverName") ?: "",
                        weaverPhone = doc.getString("weaverPhone") ?: ""
                    )
                    sarees.add(saree)
                }
                
                allSarees.clear()
                allSarees.addAll(sarees)
                sareeAdapter.updateList(allSarees)
            }
    }

    private fun showAddSareeDialog() {
        selectedImageUri = null
        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_saree, null)
        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        val etName = dialogView.findViewById<TextInputEditText>(R.id.etSareeName)
        val etPrice = dialogView.findViewById<TextInputEditText>(R.id.etSareePrice)
        val etWeaver = dialogView.findViewById<TextInputEditText>(R.id.etWeaverName)
        val etPhone = dialogView.findViewById<TextInputEditText>(R.id.etWeaverPhone)
        val btnSelect = dialogView.findViewById<MaterialButton>(R.id.btnSelectImage)
        val btnAdd = dialogView.findViewById<MaterialButton>(R.id.btnAddSaree)
        previewImageView = dialogView.findViewById(R.id.ivPreview)

        btnSelect.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        btnAdd.setOnClickListener {
            val name = etName.text.toString().trim()
            val priceStr = etPrice.text.toString().trim()
            val price = priceStr.toDoubleOrNull() ?: 0.0
            val weaver = etWeaver.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            
            val finalImageUrl = selectedImageUri?.toString() ?: ""

            if (name.isNotEmpty() && finalImageUrl.isNotEmpty() && phone.isNotEmpty()) {
                val sareeData = hashMapOf(
                    "name" to name,
                    "price" to price,
                    "imageUrl" to finalImageUrl,
                    "weaverName" to if (weaver.isBlank()) "Guest Weaver" else weaver,
                    "weaverPhone" to phone,
                    "timestamp" to System.currentTimeMillis()
                )
                
                db.collection("sarees").add(sareeData)
                    .addOnSuccessListener {
                        dialog.dismiss()
                        Toast.makeText(requireContext(), "Saree added successfully!", Toast.LENGTH_SHORT).show()
                    }
                    .addOnFailureListener {
                        Toast.makeText(requireContext(), "Failed to save", Toast.LENGTH_SHORT).show()
                    }
            } else {
                Toast.makeText(requireContext(), "Please fill Name, Phone, and select an Image", Toast.LENGTH_SHORT).show()
            }
        }

        dialog.show()
    }

    private fun setupRecyclerView() {
        sareeAdapter = SareeAdapter(allSarees.toMutableList()) { saree, position ->
            showDeleteConfirmation(saree, position)
        }
        binding.rvGallery.layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        binding.rvGallery.adapter = sareeAdapter
    }

    private fun showDeleteConfirmation(saree: Saree, position: Int) {
        AlertDialog.Builder(requireContext())
            .setTitle("Remove Saree")
            .setMessage("Remove '${saree.name}' from your gallery?")
            .setPositiveButton("Remove") { _, _ ->
                db.collection("sarees").document(saree.id).delete()
            }
            .setNegativeButton("Keep", null)
            .show()
    }

    private fun setupSearch() {
        binding.searchSaree.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filter(query)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filter(newText)
                return true
            }
        })
    }

    private fun filter(text: String?) {
        val filteredList = if (text.isNullOrBlank()) {
            allSarees
        } else {
            allSarees.filter {
                it.name.lowercase(Locale.ROOT).contains(text.lowercase(Locale.ROOT)) ||
                it.weaverName.lowercase(Locale.ROOT).contains(text.lowercase(Locale.ROOT))
            }
        }
        sareeAdapter.updateList(filteredList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
