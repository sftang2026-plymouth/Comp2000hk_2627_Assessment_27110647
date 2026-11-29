package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.TextView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TimeSelectFragment extends Fragment {

    private TimeSelectViewModel mViewModel;

    public static TimeSelectFragment newInstance() {
        return new TimeSelectFragment();
    }

    private List<TimeSelectViewModel.BookingDayTime> occupied = new ArrayList<>();
    private String currentDate = "";
    private String currentTime = "";
    private String currentRoom = "";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_time_select, container, false);

        v.findViewById(R.id.ib_back).setOnClickListener(view -> {
            getActivity().getOnBackPressedDispatcher().onBackPressed();
        });

        View.OnClickListener buttonClicks = view -> {
            if (view.getId() == R.id.btn_m1) {
                currentRoom = "M1";
            } else if (view.getId() == R.id.btn_m2) {
                currentRoom = "M2";
            } else if (view.getId() == R.id.btn_m3) {
                currentRoom = "M3";
            } else if (view.getId() == R.id.btn_m4) {
                currentRoom = "M4";
            } else if (view.getId() == R.id.btn_m5) {
                currentRoom = "M5";
            } else if (view.getId() == R.id.btn_s1) {
                currentRoom = "S1";
            } else if (view.getId() == R.id.btn_s2) {
                currentRoom = "S2";
            }
            v.findViewById(R.id.btn_m1).setSelected(view.getId() == R.id.btn_m1);
            v.findViewById(R.id.btn_m2).setSelected(view.getId() == R.id.btn_m2);
            v.findViewById(R.id.btn_m3).setSelected(view.getId() == R.id.btn_m3);
            v.findViewById(R.id.btn_m4).setSelected(view.getId() == R.id.btn_m4);
            v.findViewById(R.id.btn_m5).setSelected(view.getId() == R.id.btn_m5);
            v.findViewById(R.id.btn_s1).setSelected(view.getId() == R.id.btn_s1);
            v.findViewById(R.id.btn_s2).setSelected(view.getId() == R.id.btn_s2);
            checkNext();
        };
        v.findViewById(R.id.btn_m1).setOnClickListener(buttonClicks);
        v.findViewById(R.id.btn_m2).setOnClickListener(buttonClicks);
        v.findViewById(R.id.btn_m3).setOnClickListener(buttonClicks);
        v.findViewById(R.id.btn_m4).setOnClickListener(buttonClicks);
        v.findViewById(R.id.btn_m5).setOnClickListener(buttonClicks);
        v.findViewById(R.id.btn_s1).setOnClickListener(buttonClicks);
        v.findViewById(R.id.btn_s2).setOnClickListener(buttonClicks);

        checkBundle(getArguments(), v);
        checkBundle(savedInstanceState, v);

        LocalDate newDate = LocalDate.parse(currentDate);
        String dateText = newDate.format(DateTimeFormatter.ofPattern("dd MMMM, yyyy", Locale.getDefault()));

        ((TextView) v.findViewById(R.id.tv_date)).setText(dateText);

        return v;
    }

    public void checkBundle(Bundle bundle, View view) {
        if (bundle != null && bundle.containsKey("Date")) {
            this.currentDate = bundle.getString("Date");
        }
    }

    public void checkNext() {
        if (!this.currentTime.isEmpty()) {
            boolean m1Occupied = occupied.stream().anyMatch(bookingDayTime -> bookingDayTime.time.equals(currentTime) && bookingDayTime.roomsOccupied.contains("M1"));
            boolean m2Occupied = occupied.stream().anyMatch(bookingDayTime -> bookingDayTime.time.equals(currentTime) && bookingDayTime.roomsOccupied.contains("M2"));
            boolean m3Occupied = occupied.stream().anyMatch(bookingDayTime -> bookingDayTime.time.equals(currentTime) && bookingDayTime.roomsOccupied.contains("M3"));
            boolean m4Occupied = occupied.stream().anyMatch(bookingDayTime -> bookingDayTime.time.equals(currentTime) && bookingDayTime.roomsOccupied.contains("M4"));
            boolean m5Occupied = occupied.stream().anyMatch(bookingDayTime -> bookingDayTime.time.equals(currentTime) && bookingDayTime.roomsOccupied.contains("M5"));
            boolean s1Occupied = occupied.stream().anyMatch(bookingDayTime -> bookingDayTime.time.equals(currentTime) && bookingDayTime.roomsOccupied.contains("S1"));
            boolean s2Occupied = occupied.stream().anyMatch(bookingDayTime -> bookingDayTime.time.equals(currentTime) && bookingDayTime.roomsOccupied.contains("S2"));
            setTextColor((getView().findViewById(R.id.btn_m1)), m1Occupied ? 2 : 0, true);
            setTextColor((getView().findViewById(R.id.btn_m2)), m2Occupied ? 2 : 0, true);
            setTextColor((getView().findViewById(R.id.btn_m3)), m3Occupied ? 2 : 0, true);
            setTextColor((getView().findViewById(R.id.btn_m4)), m4Occupied ? 2 : 0, true);
            setTextColor((getView().findViewById(R.id.btn_m5)), m5Occupied ? 2 : 0, true);
            setTextColor((getView().findViewById(R.id.btn_s1)), s1Occupied ? 2 : 0, true);
            setTextColor((getView().findViewById(R.id.btn_s2)), s2Occupied ? 2 : 0, true);

        }

        if (!this.currentDate.isEmpty() && !this.currentTime.isEmpty() && !this.currentRoom.isEmpty()) {

            Bundle b = new Bundle();
            b.putString("Date", currentDate);
            b.putString("Time", currentTime);
            b.putString("Room", currentRoom);
            if (getArguments() != null && getArguments().containsKey("Name")) {
                b.putString("Name", getArguments().getString("Name"));
            }

            getParentFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_home_fragment, BookingFragment.class, b)
                    .addToBackStack(null)
                    .commit();
        }
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        TimeAdapter timeAdapter = new TimeAdapter();
        timeAdapter.setListener((adapter, item, position) -> {
            currentTime = item;
            checkNext();
        });
        ((RecyclerView)getView().findViewById(R.id.rv_time)).setAdapter(timeAdapter);

        mViewModel = new ViewModelProvider(this).get(TimeSelectViewModel.class);
        mViewModel.getTime().observe(getViewLifecycleOwner(), timeAdapter::setItems);
        mViewModel.getBookingDayTime().observe(getViewLifecycleOwner(), data -> {
            occupied = data.stream().filter(bookingDayTime -> bookingDayTime.date.format(DateTimeFormatter.ISO_DATE).equals(currentDate)).collect(Collectors.toList());
            timeAdapter.setOccupied(occupied);
            timeAdapter.notifyDataSetChanged();
        });
    }

    @Override
    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        currentTime = "";
        currentRoom = "";
    }

    public static class TimeAdapter extends BaseAdapter<String, TimeViewHolder> {

        private List<TimeSelectViewModel.BookingDayTime> _occupied;

        public void setOccupied(List<TimeSelectViewModel.BookingDayTime> o) {
            this._occupied = o;
        }

        @Override
        protected int getLayoutResId(int viewType) {
            return R.layout.item_time;
        }

        @Override
        protected Function<View, TimeViewHolder> viewHolderFactory() {
            return TimeViewHolder::new;
        }

        @Override
        protected void setItemToViewHolder(TimeViewHolder holder, int position, String item) {
            holder.tvTitle.setText(item);
            holder.tvTitle.setSelected(position == selectedPosition);
            if (_occupied.stream().anyMatch(bookingDayTime -> Objects.equals(bookingDayTime.time, item) && bookingDayTime.roomsOccupied.size() == 7)) {
                TimeSelectFragment.setTextColor(holder.tvTitle, 2);
            } else if (_occupied.stream().anyMatch(bookingDayTime -> Objects.equals(bookingDayTime.time, item))) {
                TimeSelectFragment.setTextColor(holder.tvTitle, 1);
            } else {
                TimeSelectFragment.setTextColor(holder.tvTitle, 0);
            }
        }
    }

    public static class TimeViewHolder extends RecyclerView.ViewHolder {
        MaterialButton tvTitle;

        public TimeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_time);
        }
    }

    public static void setTextColor(MaterialButton button, int type) {
        setTextColor(button, type, false);
    }

    public static void setTextColor(MaterialButton button, int type, boolean invertDefault) {
        if (type == 0) {
            button.setTextColor(ContextCompat.getColor(button.getContext(), invertDefault ? R.color.white : R.color.black));
        } else if (type == 1) {
            button.setTextColor(ContextCompat.getColor(button.getContext(), R.color.orange));
        } else if (type == 2) {
            button.setTextColor(ContextCompat.getColor(button.getContext(), R.color.red));
        }
    }

    public static void setTextColor(TextView textView, int type) {
        if (type == 0) {
            textView.setTextColor(Util.getThemeColor(textView.getContext(), android.R.attr.textColorPrimary));
        } else if (type == 1) {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.orange));
        } else if (type == 2) {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.red));
        }
    }
}