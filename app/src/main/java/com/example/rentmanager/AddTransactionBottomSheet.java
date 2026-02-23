package com.example.rentmanager;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.textfield.TextInputEditText;

public class AddTransactionBottomSheet extends BottomSheetDialogFragment {

    private boolean isIncome = true;
    private TextView btnIncome, btnExpense;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.modal_add_transaction, container, false);

        btnIncome = view.findViewById(R.id.btnIncome);
        btnExpense = view.findViewById(R.id.btnExpense);
        TextInputEditText etAmount = view.findViewById(R.id.etAmount);
        TextInputEditText etDescription = view.findViewById(R.id.etDescription);
        Button btnSave = view.findViewById(R.id.btnSave);

        btnIncome.setOnClickListener(v -> setTransactionType(true));
        btnExpense.setOnClickListener(v -> setTransactionType(false));

        btnSave.setOnClickListener(v -> {
            String amount = etAmount.getText() != null ? etAmount.getText().toString() : "";
            if (amount.isEmpty()) {
                Toast.makeText(getContext(), "Please enter an amount", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(getContext(), "Transaction Saved!", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        return view;
    }

    private void setTransactionType(boolean isIncomeSelected) {
        this.isIncome = isIncomeSelected;
        if (isIncomeSelected) {
            btnIncome.setTextColor(Color.parseColor("#34d399"));
            btnExpense.setTextColor(Color.parseColor("#94a3b8"));
        } else {
            btnIncome.setTextColor(Color.parseColor("#94a3b8"));
            btnExpense.setTextColor(Color.parseColor("#fb7185"));
        }
    }
}