package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class ProfileViewModel extends ViewModel {

    private final MutableLiveData<Profile> itemProfile = new MutableLiveData<>();

    public static class Profile {
        private final String imagePath;
        private final String name;
        private final String role;
        private final String email;

        public Profile(String imagePath, String name, String role, String email) {
            this.imagePath = imagePath;
            this.name = name;
            this.role = role;
            this.email = email;
        }

        public String getImagePath() {
            return imagePath;
        }

        public String getName() {
            return name;
        }

        public String getRole() {
            return role;
        }

        public String getEmail() {
            return email;
        }
    }

    public LiveData<Profile> getProfile() {
        return itemProfile;
    }

    public ProfileViewModel() {
        loadItems();
    }

    public void loadItems() {
        itemProfile.setValue(new Profile(
                "https://i.pravatar.cc/150?img=3",
                "Sarah Goodwill",
                "Employee",
                "sarah@company.com"
        ));
    }
}