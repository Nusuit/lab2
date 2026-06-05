package com.kien.lab2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class FirstFragment extends Fragment {

    public interface OnMessageSendListener {
        void onMessageSend(String message);
    }

    private OnMessageSendListener listener;

    public static FirstFragment newInstance(String message) {
        FirstFragment fragment = new FirstFragment();
        Bundle args = new Bundle();
        args.putString("message_key", message);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnMessageSendListener) {
            listener = (OnMessageSendListener) context;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_first, container, false);

        TextView txt = view.findViewById(R.id.txtMessage);
        Button btnSend = view.findViewById(R.id.btnSendData);

        if (getArguments() != null) {
            txt.setText(getArguments().getString("message_key"));
        }

        btnSend.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMessageSend("Hello from FirstFragment");
            }
        });

        return view;
    }
}