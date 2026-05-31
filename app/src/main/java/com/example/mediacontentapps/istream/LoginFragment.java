package com.example.mediacontentapps.istream;

import android.os.Bundle;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mediacontentapps.MainActivity;
import com.example.mediacontentapps.R;
import com.example.mediacontentapps.data.AppDatabase;
import com.example.mediacontentapps.data.User;
import com.google.android.material.textfield.TextInputEditText;

public class LoginFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);
        TextInputEditText edtUsername = view.findViewById(R.id.edtUsername);
        TextInputEditText edtPassword = view.findViewById(R.id.edtPassword);
        TextView txtLoginError = view.findViewById(R.id.txtLoginError);
        Button btnBackToTasks = view.findViewById(R.id.btnBackToTasks);
        Button btnLogin = view.findViewById(R.id.btnLogin);
        Button btnSignup = view.findViewById(R.id.btnSignup);

        prepareKeyboard(edtUsername);
        prepareKeyboard(edtPassword);

        edtPassword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                btnLogin.performClick();
                return true;
            }
            return false;
        });

        btnLogin.setOnClickListener(v -> {
            String username = edtUsername.getText() != null
                    ? edtUsername.getText().toString().trim() : "";
            String password = edtPassword.getText() != null
                    ? edtPassword.getText().toString().trim() : "";
            txtLoginError.setVisibility(View.GONE);
            if (username.isEmpty()) {
                showLoginError(txtLoginError, "Username cannot be empty");
                return;
            }
            if (password.isEmpty()) {
                showLoginError(txtLoginError, "Password cannot be empty");
                return;
            }
            AppDatabase db = AppDatabase.getInstance(requireContext());
            User existingUser = db.userDao().getUserByUsername(username);
            if (existingUser == null) {
                showLoginError(txtLoginError, "User not found");
                return;
            }

            User user = db.userDao().login(username, password);
            if (user == null) {
                showLoginError(txtLoginError, "Incorrect password");
            } else {
                SessionManager.saveLogin(requireContext(), user.id, user.fullName);
                ((MainActivity) requireActivity()).loginUser(user.id, user.fullName);
            }
        });

        btnBackToTasks.setOnClickListener(v -> ((MainActivity) requireActivity()).openTaskSelection());
        btnSignup.setOnClickListener(v -> ((MainActivity) requireActivity()).showSignup());
        return view;
    }

    private void showLoginError(TextView txtLoginError, String message) {
        txtLoginError.setText(message);
        txtLoginError.setVisibility(View.VISIBLE);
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
