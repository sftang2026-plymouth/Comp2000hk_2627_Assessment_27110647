package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CalendarViewModel extends ViewModel {

    private final MutableLiveData<List<BookingDay>> dayOccupied = new MutableLiveData<>();

    public static class BookingDay {
        public LocalDate date;
        public float percent;

        public BookingDay(LocalDate date, float percent) {
            this.date = date;
            this.percent = percent;
        }
    }
    public LiveData<List<BookingDay>> getBookingDay() {
        return dayOccupied;
    }

    public CalendarViewModel() {
        loadItems();
    }

    public void loadItems() {
        List<BookingDay> listDay = new ArrayList<>();
        listDay.add(new BookingDay(LocalDate.of(2026, 12, 5), 0.3f));
        listDay.add(new BookingDay(LocalDate.of(2027, 1, 15), 0.2f));
        dayOccupied.setValue(listDay);
    }

}