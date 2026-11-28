package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class TimeSelectViewModel extends ViewModel {
    private final MutableLiveData<List<BookingDayTime>> dayTimeOccupied = new MutableLiveData<>();
    private final MutableLiveData<List<String>> itemTime = new MutableLiveData<>();
    public LiveData<List<String>> getTime() {
        return itemTime;
    }

    public static class BookingDayTime {
        public LocalDate date;
        public String time;
        public List<String> roomsOccupied;

        public BookingDayTime(LocalDate date, String time, List<String> roomsOccupied) {
            this.date = date;
            this.time = time;
            this.roomsOccupied = roomsOccupied;
        }
    }
    public LiveData<List<BookingDayTime>> getBookingDayTime() {
        return dayTimeOccupied;
    }

    public TimeSelectViewModel() {
        loadItems();
    }

    public void loadItems() {
        List<BookingDayTime> listDay = new ArrayList<>();
        listDay.add(new BookingDayTime(LocalDate.of(2026, 12, 5), "10:15", List.of("M2")));
        listDay.add(new BookingDayTime(LocalDate.of(2026, 12, 5), "10:30", List.of("M5")));
        listDay.add(new BookingDayTime(LocalDate.of(2026, 12, 5), "11:15", List.of("M1", "M2", "M3", "M4", "M5", "S1", "S2")));
        listDay.add(new BookingDayTime(LocalDate.of(2027, 1, 15), "10:45", List.of("M3")));
        listDay.add(new BookingDayTime(LocalDate.of(2027, 1, 15), "11:00", List.of("M3")));
        listDay.add(new BookingDayTime(LocalDate.of(2027, 1, 15), "12:30", List.of("M1", "M2", "M3", "M4", "M5", "S1", "S2")));
        dayTimeOccupied.setValue(listDay);

        List<String> listTime = new ArrayList<>();
        for (int i = 9; i < 22; i++) {
            for (int j = 0; j < 60; j += 15) {
                listTime.add(String.format(Locale.getDefault(), "%d:%02d", i, j));
            }
        }
        itemTime.setValue(listTime);
    }
}