package com.example.loginpage1;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class verificationDalogfragment extends DialogFragment {

    private EditText etOtp;
    private Button btnVerify;
    private TextView tvResend;

    private VerificationListener listener;

    public interface VerificationListener {
        void onOtpVerified(String otp);
        void onResendClicked();
    }

    public static verificationDalogfragment newInstance(String mode, EditText phone) {
        verificationDalogfragment fragment = new verificationDalogfragment();
        Bundle args = new Bundle();
        args.putString("mode", mode); // "phone" or "email"
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof VerificationListener) {
            listener = (VerificationListener) context;
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_verification_dialogfragment, container, false);

        etOtp = view.findViewById(R.id.etOtp);
        btnVerify = view.findViewById(R.id.btnVerify);
        tvResend = view.findViewById(R.id.tvResend);

        String mode = getArguments() != null ? getArguments().getString("mode") : "phone";
        TextView tvTitle = view.findViewById(R.id.tvTitle);
        TextView tvSubtitle = view.findViewById(R.id.tvSubtitle);

        if (mode.equals("email")) {
            tvTitle.setText("Email Verification");
            tvSubtitle.setText("Click the link sent to your email");
            etOtp.setVisibility(View.GONE); // no OTP for email
        }

        btnVerify.setOnClickListener(v -> {
            if (mode.equals("phone")) {
                String otp = etOtp.getText().toString().trim();
                if (otp.length() == 6) {
                    if (listener != null) listener.onOtpVerified(otp);
                    dismiss();
                } else {
                    Toast.makeText(getContext(), "Enter valid OTP", Toast.LENGTH_SHORT).show();
                }
            } else {
                // For email, assume verified after user clicks in mail
                if (listener != null) listener.onOtpVerified("email_verified");
                dismiss();
            }
        });

        tvResend.setOnClickListener(v -> {
            if (listener != null) listener.onResendClicked();
        });

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }
}