package com.smartlibrary.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartlibrary.data.database.AppDatabase
import com.smartlibrary.data.repository.LibraryRepository
import com.smartlibrary.databinding.FragmentAdminDashboardBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AdminDashboardFragment : Fragment() {

    private var _binding: FragmentAdminDashboardBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: LibraryRepository
    private lateinit var adapter: LoanReportAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Repository
        val database = AppDatabase.getDatabase(requireContext(), lifecycleScope)
        repository = LibraryRepository(database.userDao(), database.bookDao(), database.loanDao())

        setupRecyclerView()
        observeStatsAndReports()
    }

    private fun setupRecyclerView() {
        adapter = LoanReportAdapter(emptyList()) { loan ->
            processReturn(loan.id)
        }
        binding.rvLoanReport.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@AdminDashboardFragment.adapter
        }
    }

    private fun observeStatsAndReports() {
        // Observe Total Books
        lifecycleScope.launch {
            repository.allBooksFlow.collect { books ->
                binding.tvStatTotalBooks.text = books.size.toString()
            }
        }

        // Observe Active Loans
        lifecycleScope.launch {
            repository.activeLoanCountFlow.collect { activeCount ->
                binding.tvStatActiveLoans.text = activeCount.toString()
            }
        }

        // Observe Total Loans
        lifecycleScope.launch {
            repository.totalLoanCountFlow.collect { totalCount ->
                binding.tvStatTotalTransactions.text = totalCount.toString()
            }
        }

        // Observe Loans List for Report
        lifecycleScope.launch {
            repository.allLoansFlow.collect { loans ->
                adapter.updateData(loans)
                if (loans.isEmpty()) {
                    binding.tvEmptyReport.visibility = View.VISIBLE
                    binding.rvLoanReport.visibility = View.GONE
                } else {
                    binding.tvEmptyReport.visibility = View.GONE
                    binding.rvLoanReport.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun processReturn(loanId: Int) {
        val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
        lifecycleScope.launch {
            val success = repository.returnBook(loanId, currentDate)
            if (success) {
                Toast.makeText(requireContext(), "Buku berhasil dikembalikan!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Gagal memproses pengembalian.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
