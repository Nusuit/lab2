package com.kien.lab2;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class MyDialogFragment extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_custom, null, false);

        view.findViewById(R.id.btnCloseDialog).setOnClickListener(v -> dismiss());

        return new AlertDialog.Builder(requireContext())
                .setTitle("DialogFragment")
                .setView(view)
                .create();
    }
}
