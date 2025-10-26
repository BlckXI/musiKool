package com.example.musikool.ui.Fragments.profile

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.Navigation
import com.example.musikool.API.SecureStorage
import com.example.musikool.DTOs.Response.Auth.LoginResponse
import com.example.musikool.R
import com.example.musikool.Repositories.AuthRepository
import com.example.musikool.Repositories.UserRepository
import com.example.musikool.databinding.FragmentProfileBinding
import com.example.musikool.ui.Activities.MainActivity

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    // This property is only valid between onCreateView and onDestroyView.

    private val binding get() = _binding!!
    private lateinit var userRepository: UserRepository


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as MainActivity).setProfileButtonVisibility(false)
    }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        val view = binding.root

        val loginResponse = SecureStorage.getObject(requireContext(), "Token", LoginResponse::class.java)

        if(loginResponse != null && loginResponse.token.isNotEmpty())
        {
            userRepository = UserRepository(requireContext())

            val userName = loginResponse.user.name
            (requireActivity() as AppCompatActivity).supportActionBar?.title = userName
            showUser(loginResponse.user.name)

            binding.cardMySongs.setOnClickListener {
                val bundle = Bundle().apply {
                    putInt("user_id", loginResponse.user.id)
                }

                val navController = Navigation.findNavController(it)
                navController.navigate(R.id.nav_my_songs, bundle)
            }

            binding.cardFavoriteArtists.setOnClickListener {
                val bundle = Bundle().apply {
                    putInt("user_id", loginResponse.user.id)
                    putString("model","User")
                }

                val navController = Navigation.findNavController(it)
                navController.navigate(R.id.nav_favorites, bundle)

                
            }

            binding.cardFavoriteSongs.setOnClickListener {
                val bundle = Bundle().apply {
                    putInt("user_id", loginResponse.user.id)
                    putString("model","Song")
                }

                val navController = Navigation.findNavController(it)
                navController.navigate(R.id.nav_favorites, bundle)

                
            }

            binding.cardFavoriteChords.setOnClickListener {
                val bundle = Bundle().apply {
                    putInt("user_id", loginResponse.user.id)
                    putString("model","Chord")
                }

                val navController = Navigation.findNavController(it)
                navController.navigate(R.id.nav_favorites, bundle)

                
            }

            binding.btnLogout.visibility = View.VISIBLE
            binding.btnLogout.setOnClickListener {
                var authRepo = AuthRepository(requireContext())
                authRepo.logout( {
                    result -> requireActivity().runOnUiThread {
                    result.onSuccess {
                            response ->
                        Toast.makeText(requireContext(), "Sesión cerrada", Toast.LENGTH_SHORT).show()
                        SecureStorage.clear(requireContext())

                        val intent = Intent(requireContext(), MainActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        requireActivity().finish()
                    }
                    result.onFailure {
                            error -> Toast.makeText(requireContext(), "Error: $error", Toast.LENGTH_SHORT).show()
                    }
                }
                })
            }
        }else{
            val navController = Navigation.findNavController(requireActivity(), R.id.nav_host_fragment_content_main)
            navController.navigate(R.id.nav_songs)
        }

        return view
    }


    private fun showUser(username: String) {
        binding.edtUsername.setText(username)
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }




//    private fun updateUserAPI(
//        userId: Int
//    ) {
//        viewLifecycleOwner.lifecycleScope.launch {
//            binding.progressBar.root.visibility = View.VISIBLE
//            binding.emptyStateContainer.root.visibility = View.GONE
//
//            userRepository.getUser( userId, "artist,genre") { result ->
//                requireActivity().runOnUiThread {
//                    if (_binding == null || !isAdded) return@runOnUiThread
//                    binding.progressBar.root.visibility = View.GONE
//
//                    result.onSuccess { response ->
//                        if (response == null) {
//                            binding.emptyStateContainer.root.visibility = View.VISIBLE
//                        } else {
//
//                            binding.emptyStateContainer.root.visibility = View.GONE
//                        }
//
//                    }
//                    result.onFailure { error ->
//                        Toast.makeText(
//                            requireContext(),
//                            "Error: ${error.message}",
//                            Toast.LENGTH_SHORT
//                        ).show()
//                        binding.emptyStateContainer.root.visibility = View.VISIBLE
//                    }
//                }
//            }
//        }
//
//    }
}