package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ViewKt;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.kizitonwose.calendar.core.CalendarDay;
import com.kizitonwose.calendar.core.CalendarMonth;
import com.kizitonwose.calendar.core.DayPosition;
import com.kizitonwose.calendar.view.CalendarView;
import com.kizitonwose.calendar.view.MonthDayBinder;
import com.kizitonwose.calendar.view.MonthHeaderFooterBinder;
import com.kizitonwose.calendar.view.ViewContainer;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CalendarFragment extends Fragment {

    private CalendarViewModel mViewModel;

    public static CalendarFragment newInstance() {
        return new CalendarFragment();
    }

    private LocalDate selectedDate = null;
    private List<CalendarViewModel.BookingDay> occupied = new ArrayList<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_calendar, container, false);

        CalendarView calendarView = v.findViewById(R.id.cv_day);
        calendarView.setDayBinder(new MonthDayBinder<DayViewContainer>() {
            @NonNull
            @Override
            public DayViewContainer create(@NonNull View view) {
                return new DayViewContainer(view);
            }

            @Override
            public void bind(@NonNull DayViewContainer container, CalendarDay calendarDay) {
                container.day = calendarDay;
                TextView textView = container.calendarDayText;
                textView.setText(String.valueOf(calendarDay.getDate().getDayOfMonth()));

                if (calendarDay.getPosition() == DayPosition.MonthDate) {
                    textView.setVisibility(View.VISIBLE);
                    if (occupied.stream().anyMatch(bookingDay -> calendarDay.getDate().equals(bookingDay.date) && bookingDay.percent >= 1)) {
                        textView.setTextColor(ContextCompat.getColor(container.getView().getContext(), R.color.red));
                    } else if (occupied.stream().anyMatch(bookingDay -> calendarDay.getDate().equals(bookingDay.date))) {
                        textView.setTextColor(ContextCompat.getColor(container.getView().getContext(), R.color.orange));
                    } else {
                        textView.setTextColor(Util.getThemeColor(container.getView().getContext(), android.R.attr.textColorPrimary));
                    }

                } else {
                    textView.setTextColor(Color.GRAY);
                    textView.setBackgroundColor(Color.TRANSPARENT);
                }
            }
        });
        calendarView.setMonthHeaderBinder(new MonthHeaderFooterBinder<MonthHeaderContainer>() {
            @NonNull
            @Override
            public MonthHeaderContainer create(@NonNull View view) {
                return new MonthHeaderContainer(view);
            }

            @Override
            public void bind(@NonNull MonthHeaderContainer container, CalendarMonth calendarMonth) {
                String monthName = calendarMonth.getYearMonth().getMonth()
                        .getDisplayName(TextStyle.FULL, Locale.getDefault());
                int year = calendarMonth.getYearMonth().getYear();
                container.textView.setText(monthName + " " + year);
            }
        });

        YearMonth currentMonth = YearMonth.now();
        YearMonth startMonth = YearMonth.now();
        YearMonth endMonth = currentMonth.plusMonths(3);
        DayOfWeek firstDayOfWeek = WeekFields.of(Locale.getDefault()).getFirstDayOfWeek();

        calendarView.setup(startMonth, endMonth, firstDayOfWeek);
        calendarView.scrollToMonth(currentMonth);

        return v;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        CalendarView calendarView = getView().findViewById(R.id.cv_day);

        mViewModel = new ViewModelProvider(this).get(CalendarViewModel.class);
        mViewModel.getBookingDay().observe(getViewLifecycleOwner(), data -> {
            occupied = data;
            calendarView.notifyCalendarChanged();
        });
    }

    public class DayViewContainer extends ViewContainer {
        public final MaterialButton calendarDayText;
        public CalendarDay day;

        public DayViewContainer(@NonNull View view) {
            super(view);
            calendarDayText = view.findViewById(R.id.tv_calendar_day);

            calendarDayText.setOnClickListener(v -> {
                if (day.getPosition() == DayPosition.MonthDate) {

                    Bundle b = new Bundle();
                    b.putString("Date", day.getDate().format(DateTimeFormatter.ISO_DATE));
                    if (getArguments() != null && getArguments().containsKey("Name")) {
                        b.putString("Name", getArguments().getString("Name"));
                    }

//                    NavHostFragment navHostFragment = (NavHostFragment) getParentFragmentManager().findFragmentById(R.id.nav_host_home_fragment);
//                    navHostFragment.getNavController().navigate(R.id.action_to_TimeSelectFragment);



                    getParentFragmentManager().beginTransaction()
                            .replace(R.id.nav_host_home_fragment, TimeSelectFragment.class, b)
                            .addToBackStack(null)
                            .commit();

//                    LocalDate oldDate = selectedDate;
//                    selectedDate = day.getDate();
//
//                    CalendarView calendarView = getView().findViewById(R.id.cv_day);
//                    calendarView.notifyDateChanged(selectedDate);
//                    if (oldDate != null) {
//                        calendarView.notifyDateChanged(oldDate);
//                    }
                }
            });
        }
    }

    public static class MonthHeaderContainer extends ViewContainer {
        public final TextView textView;

        public MonthHeaderContainer(@NonNull View view) {
            super(view);
            textView = view.findViewById(R.id.tv_month_header);
        }
    }
}