package com.smartlibrary.ui.user

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartlibrary.data.database.AppDatabase
import com.smartlibrary.data.repository.LibraryRepository
import com.smartlibrary.databinding.FragmentLoanHistoryBinding
import kotlinx.coroutines.launch

class LoanHistoryFragment : Fragment() {

    private var _binding: FragmentLoanHistoryBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: LibraryRepository
    private lateinit var adapter: LoanAdapter
    private var userId: Int = -1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoanHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Repository
        val database = AppDatabase.getDatabase(requireContext(), lifecycleScope)
        repository = LibraryRepository(database.userDao(), database.bookDao(), database.loanDao())

        // Get user session
        val sharedPref = requireActivity().getSharedPreferences("smart_library_prefs", Context.MODE_PRIVATE)
        userId = sharedPref.getInt("user_id", -1)

        setupRecyclerView()
        observeLoanHistory()
    }

    private fun setupRecyclerView() {
        adapter = LoanAdapter(emptyList()) { loan ->
            // Open book detail when clicking a loan item
            val intent = Intent(requireContext(), BookDetailActivity::class.java).apply {
                putExtra("book_id", loan.bookId)
            }
            startActivity(intent)
        }
        binding.rvLoanHistory.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@LoanHistoryFragment.adapter
        }
    }

    private fun observeLoanHistory() {
        lifecycleScope.launch {
            repository.getLoansByUserIdFlow(userId).collect { loans ->
                adapter.updateData(loans)
                if (loans.isEmpty()) {
                    binding.tvEmptyState.visibility = View.VISIBLE
                    binding.rvLoanHistory.visibility = View.GONE
                } else {
                    binding.tvEmptyState.visibility = View.GONE
                    binding.rvLoanHistory.visibility = View.VISIBLE
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
