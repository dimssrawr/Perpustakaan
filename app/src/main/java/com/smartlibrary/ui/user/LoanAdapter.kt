package com.smartlibrary.ui.user

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.smartlibrary.R
import com.smartlibrary.data.model.Loan
import com.smartlibrary.databinding.ItemLoanBinding

class LoanAdapter(
    private var loans: List<Loan>,
    private val onItemClick: (Loan) -> Unit
) : RecyclerView.Adapter<LoanAdapter.LoanViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LoanViewHolder {
        val binding = ItemLoanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LoanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LoanViewHolder, position: Int) {
        holder.bind(loans[position])
    }

    override fun getItemCount(): Int = loans.size

    fun updateData(newLoans: List<Loan>) {
        loans = newLoans
        notifyDataSetChanged()
    }

    inner class LoanViewHolder(private val binding: ItemLoanBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(loan: Loan) {
            binding.tvBookTitle.text = loan.bookTitle
            binding.tvLoanDate.text = "Pinjam: ${loan.loanDate}"
            binding.tvReturnDate.text = "Kembali: ${loan.returnDate ?: "-"}"
            
            // Status styling
            if (loan.status == "BORROWED") {
                binding.tvLoanStatus.text = "Dipinjam"
                binding.tvLoanStatus.setBackgroundResource(R.color.status_yellow_light)
                binding.tvLoanStatus.setTextColor(ContextCompat.getColor(binding.root.context, R.color.status_yellow))
            } else {
                binding.tvLoanStatus.text = "Dikembalikan"
                binding.tvLoanStatus.setBackgroundResource(R.color.status_green_light)
                binding.tvLoanStatus.setTextColor(ContextCompat.getColor(binding.root.context, R.color.status_green))
            }

            binding.root.setOnClickListener { onItemClick(loan) }
        }
    }
}
