package com.smartlibrary.ui.user

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.smartlibrary.databinding.FragmentProfileBinding
import com.smartlibrary.ui.auth.LoginActivity

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Load user info from SharedPreferences
        val sharedPref = requireActivity().getSharedPreferences("smart_library_prefs", Context.MODE_PRIVATE)
        val username = sharedPref.getString("username", "")
        val fullName = sharedPref.getString("user_fullname", "")
        val email = sharedPref.getString("user_email", "")
        val role = sharedPref.getString("user_role", "")

        binding.tvFullname.text = fullName
        binding.tvUsername.text = username
        binding.tvEmail.text = email
        binding.tvRole.text = role

        binding.btnLogout.setOnClickListener {
            performLogout()
        }
    }

    private fun performLogout() {
        // Clear SharedPreferences session
        val sharedPref = requireActivity().getSharedPreferences("smart_library_prefs", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            clear()
            apply()
        }

        // Redirect to Login
        val intent = Intent(requireContext(), LoginActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        requireActivity().finish()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
