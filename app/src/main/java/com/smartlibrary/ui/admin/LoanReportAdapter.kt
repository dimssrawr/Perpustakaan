package com.smartlibrary.ui.admin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.smartlibrary.R
import com.smartlibrary.data.model.Loan
import com.smartlibrary.databinding.ItemLoanReportBinding

class LoanReportAdapter(
    private var loans: List<Loan>,
    private val onReturnClick: (Loan) -> Unit
) : RecyclerView.Adapter<LoanReportAdapter.ReportViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReportViewHolder {
        val binding = ItemLoanReportBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ReportViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReportViewHolder, position: Int) {
        holder.bind(loans[position])
    }

    override fun getItemCount(): Int = loans.size

    fun updateData(newLoans: List<Loan>) {
        loans = newLoans
        notifyDataSetChanged()
    }

    inner class ReportViewHolder(private val binding: ItemLoanReportBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(loan: Loan) {
            binding.tvBookTitle.text = loan.bookTitle
            binding.tvBorrowerName.text = "Peminjam: ${loan.username}"
            binding.tvLoanDate.text = "Pinjam: ${loan.loanDate}"
            binding.tvReturnDate.text = "Kembali: ${loan.returnDate ?: "-"}"

            if (loan.status == "BORROWED") {
                binding.tvLoanStatus.text = "Dipinjam"
                binding.tvLoanStatus.setBackgroundResource(R.color.status_yellow_light)
                binding.tvLoanStatus.setTextColor(ContextCompat.getColor(binding.root.context, R.color.status_yellow))
                binding.btnProcessReturn.visibility = View.VISIBLE
                binding.btnProcessReturn.setOnClickListener { onReturnClick(loan) }
            } else {
                binding.tvLoanStatus.text = "Dikembalikan"
                binding.tvLoanStatus.setBackgroundResource(R.color.status_green_light)
                binding.tvLoanStatus.setTextColor(ContextCompat.getColor(binding.root.context, R.color.status_green))
                binding.btnProcessReturn.visibility = View.GONE
            }
        }
    }
}
