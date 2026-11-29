package uk.ac.plymouth.hkuspace.sosbooking;

import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import uk.ac.plymouth.hkuspace.sosbooking.databinding.FragmentForgetpasswordBinding;

public class ForgetPasswordFragment extends Fragment {

    private FragmentForgetpasswordBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentForgetpasswordBinding.inflate(inflater, container, false);
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime());
            Insets systemBarInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            int bottomPadding = Math.max(imeInsets.bottom, systemBarInsets.bottom);

            v.setPadding(systemBarInsets.left, systemBarInsets.top, systemBarInsets.right, bottomPadding);
            return insets;
        });
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View v, Bundle savedInstanceState) {
        super.onViewCreated(v, savedInstanceState);

        v.findViewById(R.id.btn_send).setOnClickListener(view -> {
            String email = ((EditText) v.findViewById(R.id.et_email)).getText().toString().trim();
            if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(getActivity(), R.string.error_invalidemail, Toast.LENGTH_SHORT).show();
            } else {
                new MaterialAlertDialogBuilder(getActivity())
                        .setTitle(R.string.forgetpassword_popup_title)
                        .setMessage(R.string.forgetpassword_popup_message)
                        .setNegativeButton("Ok", (dialog, which) -> {
                            dialog.dismiss();
                            getActivity().getOnBackPressedDispatcher().onBackPressed();
                        })
                        .show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}