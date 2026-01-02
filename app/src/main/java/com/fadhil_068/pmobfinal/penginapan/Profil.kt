package com.fadhil_068.pmobfinal.penginapan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.fadhil_068.pmobfinal.LoginActivity
import com.fadhil_068.pmobfinal.R
import com.fadhil_068.pmobfinal.databinding.ProfilPenginapanBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser

class Profil : Fragment() {

    private var _binding: ProfilPenginapanBinding? = null
    private val binding get() = _binding!!

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ProfilPenginapanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val currentUser = auth.currentUser
        if (currentUser == null) {
            goToLogin()
            return
        }

        updateProfileUI(currentUser)


        // Logout
        val logoutAction = {
            auth.signOut()
            goToLogin()
        }

        binding.cardLogout.setOnClickListener { logoutAction() }
        binding.btnLogout.setOnClickListener { logoutAction() }
    }

    private fun updateProfileUI(user: FirebaseUser?) {
        if (user == null) {
            binding.tvName.text = "Guest"
            binding.tvEmail.text = "Not logged in"
            Glide.with(this).clear(binding.ivProfilePicture)
            binding.ivProfilePicture.setImageResource(R.drawable.ic_profile_placeholder)
            return
        }

        binding.tvEmail.text = user.email ?: "No email"

        val displayName = user.displayName?.takeIf { it.isNotEmpty() }
        if (displayName != null) {
            binding.tvName.text = displayName
        } else {
            val email = user.email.orEmpty()
            if (email.contains("@")) {
                val nameFromEmail = email.substringBefore("@")
                binding.tvName.text = nameFromEmail.replaceFirstChar { it.uppercase() }
            } else {
                binding.tvName.text = "User"
            }
        }

        Glide.with(this)
            .load(user.photoUrl)
            .placeholder(R.drawable.ic_profile_placeholder)
            .error(R.drawable.ic_profile_placeholder)
            .circleCrop()
            .transition(DrawableTransitionOptions.withCrossFade())
            .into(binding.ivProfilePicture)
    }

    private fun goToLogin() {
        val intent = Intent(requireContext(), LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        requireActivity().finishAffinity()
    }

    override fun onResume() {
        super.onResume()
        updateProfileUI(auth.currentUser)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}