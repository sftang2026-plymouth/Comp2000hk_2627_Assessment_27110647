package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class MyBookingViewModel extends ViewModel {

    private final MutableLiveData<List<BookingItem>> itemsBooking = new MutableLiveData<>();

    public static class BookingItem {
        private final String title;
        private final String room;

        private final String date;
        private final String startTime;
        private final String endTime;
        private final String user;
        private final String remark;
        private final String status;

        public BookingItem(String title, String room, String date, String startTime,
                           String endTime, String user, String remark, String status) {
            this.title = title;
            this.room = room;
            this.date = date;
            this.startTime = startTime;
            this.endTime = endTime;
            this.user = user;
            this.remark = remark;
            this.status = status;
        }

        public String getTitle() {
            return title;
        }

        public String getDateTimeString() {
            return date + " " + startTime + "-" + endTime;
        }

        public String getRoom() {
            return room;
        }

        public String getStatus() {
            return status;
        }

        public String getDate() {
            return date;
        }

        public String getStartTime() {
            return startTime;
        }

        public String getEndTime() {
            return endTime;
        }

        public String getUser() {
            return user;
        }

        public String getRemark() {
            return remark;
        }
    }

    public LiveData<List<BookingItem>> getBookingItems() {
        return itemsBooking;
    }

    public MyBookingViewModel() {
        loadItems();
    }

    public void loadItems() {
        List<BookingItem> listBooking = new ArrayList<>();
        listBooking.add(new BookingItem("General Meeting", "S1", "2026-10-25", "11:15",
                "12:30", "Staff", "", "Pending"));
        listBooking.add(new BookingItem("Standup Meeting", "S1", "2026-10-24", "15:00",
                "15:15", "Staff", "Quick discuss", "Approved"));
        itemsBooking.setValue(listBooking);
    }
}