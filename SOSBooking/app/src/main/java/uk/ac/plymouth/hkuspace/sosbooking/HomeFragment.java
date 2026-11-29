package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewKt;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.navigationrail.NavigationRailView;

import java.util.Objects;
import java.util.function.Function;

public class HomeFragment extends Fragment {

    private HomeViewModel mViewModel;

    public static HomeFragment newInstance() {
        return new HomeFragment();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);

        checkBundle(getArguments(), v);
        checkBundle(savedInstanceState, v);
        return v;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        // TODO: Use the ViewModel
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Toolbar toolbar = getActivity().findViewById(R.id.toolbar);
        if (toolbar != null) {
            ViewKt.setVisible(toolbar, false);
            NavHostFragment navHostFragment = (NavHostFragment) getActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_content_main);
            NavController navController = navHostFragment.getNavController();

            AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(R.id.nav_graph, R.id.HomeFragment).build();
            NavigationUI.setupWithNavController(toolbar, navController, appBarConfiguration);
        }

//        NavHostFragment navHostFragment = (NavHostFragment) getChildFragmentManager().findFragmentById(R.id.nav_host_home_fragment);
//        NavController navController = navHostFragment.getNavController();


//        AppCompatActivity activity = (AppCompatActivity) getActivity();
//        FragmentManager childFragmentManagerc = getChildFragmentManager();
//        childFragmentManager.addOnBackStackChangedListener(() -> {
//            activity.getSupportActionBar().setDisplayHomeAsUpEnabled(childFragmentManager.getBackStackEntryCount() > 0);
//        });

//        Toolbar toolbar = getActivity().findViewById(R.id.toolbar);
//        NavigationUI.setupWithNavController(toolbar, navController);
//        NavigationUI.setupWithNavController(bottomView, navController);

//        getChildFragmentManager().beginTransaction()
//                .replace(R.id.nav_host_home_fragment, navHostFragment)
//                .setPrimaryNavigationFragment(navHostFragment)
//                .commit();

        Function<MenuItem, Boolean> redirect = item -> {
            Class<? extends Fragment> selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.DashboardFragment) {
                selectedFragment = DashboardFragment.class;
            } else if (id == R.id.CalendarFragment) {
                selectedFragment = CalendarFragment.class;
            } else if (id == R.id.MyBookingFragment) {
                selectedFragment = MyBookingFragment.class;
            } else if (id == R.id.ApprovalFragment) {
                selectedFragment = ApprovalFragment.class;
            } else if (id == R.id.ProfileFragment) {
                selectedFragment = ProfileFragment.class;
            }
            Bundle b = new Bundle();

            if (getArguments() != null && getArguments().containsKey("Name")) {
                b.putString("Name", getArguments().getString("Name"));
            }
            if (selectedFragment != null) {
                getChildFragmentManager().beginTransaction()
                        .replace(R.id.nav_host_home_fragment, selectedFragment, b)
                        .commit();
                return true;
            }
            return false;
        };
        BottomNavigationView bottomView = view.findViewById(R.id.bottom_navigation);
        if (bottomView != null) {
            bottomView.setOnItemSelectedListener(redirect::apply);
            bottomView.setSelectedItemId(R.id.DashboardFragment);
        }
        NavigationRailView leftView = view.findViewById(R.id.left_navigation);
        if (leftView != null) {
            leftView.setOnItemSelectedListener(redirect::apply);
            leftView.setSelectedItemId(R.id.DashboardFragment);
        }
    }

    public void checkBundle(Bundle bundle, View view) {
        if (bundle != null && bundle.containsKey("Type")) {
            if (Objects.equals(bundle.getString("Type"), "Employee")) {
                BottomNavigationView bottomView = view.findViewById(R.id.bottom_navigation);
                if (bottomView != null) {
                    bottomView.getMenu().findItem(R.id.ApprovalFragment).setVisible(false);
                }
                NavigationRailView leftView = view.findViewById(R.id.left_navigation);
                if (leftView != null) {
                    leftView.getMenu().findItem(R.id.ApprovalFragment).setVisible(false);
                }

            }
        }
    }
}