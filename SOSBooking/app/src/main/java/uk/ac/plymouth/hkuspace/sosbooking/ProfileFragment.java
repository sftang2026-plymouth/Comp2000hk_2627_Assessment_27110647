package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class ProfileFragment extends Fragment {

    private ProfileViewModel mViewModel;

    public static ProfileFragment newInstance() {
        return new ProfileFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_profile, container, false);
        v.findViewById(R.id.btn_logout).setOnClickListener(view -> {
            new MaterialAlertDialogBuilder(getActivity())
                    .setMessage(R.string.profile_logout_popup)
                    .setPositiveButton("Yes", (dialog, which) -> {
                        logout();
                        dialog.dismiss();
                    })
                    .setNegativeButton("No", (dialog, which) -> {
                        dialog.dismiss();
                    })
                    .show();
        });
        v.findViewById(R.id.btn_changepassword).setOnClickListener(view -> {
            Bundle b = new Bundle();

            getParentFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_home_fragment, ChangePasswordFragment.class, b)
                    .addToBackStack(null)
                    .commit();
        });
        return v;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(ProfileViewModel.class);
        mViewModel.getProfile().observe(getViewLifecycleOwner(), profile -> {
            ((TextView)getView().findViewById(R.id.tv_user)).setText(profile.getName());
            ((TextView)getView().findViewById(R.id.tv_role)).setText(profile.getRole());
            ((TextView)getView().findViewById(R.id.tv_email)).setText(profile.getEmail());
        });
    }

    public void logout() {

        Fragment homeFragment = getParentFragmentManager().findFragmentById(R.id.nav_host_home_fragment);
        NavHostFragment.findNavController(homeFragment)
                .navigate(R.id.action_to_LoginFragment);
    }
}