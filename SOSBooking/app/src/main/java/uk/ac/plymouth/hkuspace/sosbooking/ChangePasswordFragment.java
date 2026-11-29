package uk.ac.plymouth.hkuspace.sosbooking;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ChangePasswordFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ChangePasswordFragment extends Fragment {

    public ChangePasswordFragment() {
        // Required empty public constructor
    }

    public static ChangePasswordFragment newInstance(String param1, String param2) {
        ChangePasswordFragment fragment = new ChangePasswordFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_change_password, container, false);

        v.findViewById(R.id.ib_back).setOnClickListener(view -> {
            getActivity().getOnBackPressedDispatcher().onBackPressed();
        });

        v.findViewById(R.id.btn_send).setOnClickListener(viwe -> {
            String oldpassword = ((EditText) v.findViewById(R.id.et_oldpassword)).getText().toString().trim();
            String newpassword = ((EditText) v.findViewById(R.id.et_newpassword)).getText().toString().trim();
            if (oldpassword.isEmpty() || newpassword.isEmpty() || !oldpassword.equals(newpassword)) {
                Toast.makeText(getActivity(), R.string.error_passworddistinct, Toast.LENGTH_SHORT).show();
            } else {
                new MaterialAlertDialogBuilder(getActivity())
                        .setMessage(R.string.changepassword_passwordchanged)
                        .setNegativeButton("Ok", (dialog, which) -> {
                            dialog.dismiss();
                        })
                        .show();
                getActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        });

        return v;
    }
}