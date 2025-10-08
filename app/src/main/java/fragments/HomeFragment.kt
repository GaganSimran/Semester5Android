package fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.weektwoassignment.NoteViewModel
import fragments.LogoutDialogFragment
import com.example.weektwoassignment.R
import com.example.weektwoassignment.databinding.FragmentHomeBinding


import viewmodel.SettingsActivity

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null

    private val binding
        get() = _binding!!

    private lateinit var viewModel: NoteViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        //Inflate ViewBinding
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        //Initialize ViewModel
        viewModel = ViewModelProvider(requireActivity()).get(NoteViewModel::class.java)

        //here observe username and update welcome message

        viewModel.username.observe(viewLifecycleOwner) { name ->
            binding.textWelcome.text = "Welcometo the assignment4, $name"
        }



        //here is Logout button
        binding.btnLogout.setOnClickListener {
            LogoutDialogFragment {
                findNavController().navigate(R.id.action_homeFragment_to_loginFragment)
            }.show(parentFragmentManager, "logoutDialog")
        }

        //here is Settings button
        binding.btnSettings.setOnClickListener {

            val intent = Intent(requireContext(), SettingsActivity::class.java)
            intent.putExtra("username", viewModel.username.value ?: "User")
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}