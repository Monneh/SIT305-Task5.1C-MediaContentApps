package com.example.mediacontentapps.istream;

import android.database.sqlite.SQLiteConstraintException;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mediacontentapps.R;
import com.example.mediacontentapps.data.AppDatabase;
import com.example.mediacontentapps.data.User;

public class SignUpFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_signup, container, false);
        Button btnBack = view.findViewById(R.id.btnBack);
        EditText edtFullName = view.findViewById(R.id.edtFullName);
        EditText edtUsername = view.findViewById(R.id.edtUsername);
        EditText edtPassword = view.findViewById(R.id.edtPassword);
        EditText edtConfirmPassword = view.findViewById(R.id.edtConfirmPassword);
        TextView txtSignupError = view.findViewById(R.id.txtSignupError);
        Button btnCreateAccount = view.findViewById(R.id.btnCreateAccount);
        TextView txtLoginLink = view.findViewById(R.id.txtLoginLink);

        prepareKeyboard(edtFullName);
        prepareKeyboard(edtUsername);
        prepareKeyboard(edtPassword);
        prepareKeyboard(edtConfirmPassword);

        btnBack.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());
        txtLoginLink.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());

        btnCreateAccount.setOnClickListener(v -> {
            String fullName = edtFullName.getText().toString().trim();
            String username = edtUsername.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();
            String confirmPassword = edtConfirmPassword.getText().toString().trim();
            txtSignupError.setVisibility(View.GONE);

            if (fullName.isEmpty()) {
                showSignupError(txtSignupError, "Full name cannot be empty");
                return;
            }
            if (username.isEmpty()) {
                showSignupError(txtSignupError, "Username cannot be empty");
                return;
            }
            if (password.isEmpty()) {
                showSignupError(txtSignupError, "Password cannot be empty");
                return;
            }
            if (confirmPassword.isEmpty()) {
                showSignupError(txtSignupError, "Confirm password cannot be empty");
                return;
            }
            if (password.length() < 6) {
                showSignupError(txtSignupError, "Password must be at least 6 characters");
                return;
            }
            if (!password.equals(confirmPassword)) {
                showSignupError(txtSignupError, "Passwords do not match");
                return;
            }
            try {
                AppDatabase.getInstance(requireContext()).userDao()
                        .insertUser(new User(fullName, username, password));
                Toast.makeText(getContext(), "Account created successfully", Toast.LENGTH_SHORT).show();
                requireActivity().getSupportFragmentManager().popBackStack();
            } catch (SQLiteConstraintException ex) {
                showSignupError(txtSignupError, "Username already taken");
            }
        });
        return view;
    }

    private void showSignupError(TextView txtSignupError, String message) {
        txtSignupError.setText(message);
        txtSignupError.setVisibility(View.VISIBLE);
        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
    }

    private void prepareKeyboard(EditText editText) {
        editText.setEnabled(true);
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.setClickable(true);
        editText.setOnClickListener(v -> showKeyboard(editText));
        editText.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                showKeyboard(editText);
            }
        });
    }

    private void showKeyboard(EditText editText) {
        editText.postDelayed(() -> {
            editText.requestFocus();
            InputMethodManager imm = (InputMethodManager) requireContext()
                    .getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.showSoftInput(editText, InputMethodManager.SHOW_IMPLICIT);
            }
        }, 100);
    }

}
