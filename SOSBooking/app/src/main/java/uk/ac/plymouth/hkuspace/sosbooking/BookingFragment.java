package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.core.widget.TextViewKt;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.navigationrail.NavigationRailView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Pattern;

import kotlin.Unit;

public class BookingFragment extends Fragment {

    private BookingViewModel mViewModel;

    public static BookingFragment newInstance() {
        return new BookingFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_booking, container, false);

        v.findViewById(R.id.ib_back).setOnClickListener(view -> {
            getActivity().getOnBackPressedDispatcher().onBackPressed();
        });

        if (getArguments() != null && getArguments().containsKey("Name")) {
            ((TextView)v.findViewById(R.id.tv_user)).setText(getArguments().getString("Name"));
        }
        if (getArguments() != null && getArguments().containsKey("Date")) {
            LocalDate newDate = LocalDate.parse(getArguments().getString("Date"));
            String dateText = newDate.format(DateTimeFormatter.ofPattern("dd MMMM, yyyy", Locale.getDefault()));
            ((TextView)v.findViewById(R.id.tv_date)).setText(dateText);
        }
        String tempTime = "";
        if (getArguments() != null && getArguments().containsKey("Time")) {
            tempTime = getArguments().getString("Time");
            ((TextView)v.findViewById(R.id.tv_time)).setText(tempTime);
        }
        if (getArguments() != null && getArguments().containsKey("Room")) {
            ((TextView)v.findViewById(R.id.tv_room)).setText(getArguments().getString("Room"));
        }

        if (getArguments() != null && getArguments().containsKey("Status")) {
            v.findViewById(R.id.btn_cancel).setVisibility(View.VISIBLE);
            v.findViewById(R.id.btn_submit).setVisibility(View.GONE);

            if (getArguments() != null && getArguments().containsKey("Title")) {
                ((TextView)v.findViewById(R.id.tv_title)).setText(getArguments().getString("Title"));
                ((EditText)v.findViewById(R.id.et_title)).setText(getArguments().getString("Title"));
                v.findViewById(R.id.et_title).setVisibility(View.GONE);
            }
            if (getArguments() != null && getArguments().containsKey("EndTime")) {
                ((TextView)v.findViewById(R.id.tv_time)).setText(tempTime + " - " + getArguments().getString("EndTime"));
                ((EditText)v.findViewById(R.id.et_endTime)).setText(getArguments().getString("EndTime"));
                v.findViewById(R.id.et_endTime).setVisibility(View.GONE);
            }
            if (getArguments() != null && getArguments().containsKey("Remark")) {
                ((TextView)v.findViewById(R.id.tv_remark)).setText(getArguments().getString("Remark"));
                ((EditText)v.findViewById(R.id.et_remark)).setText(getArguments().getString("Remark"));
                v.findViewById(R.id.et_remark).setVisibility(View.GONE);
            }
        }

        final String finalStartTime = tempTime;
        TextViewKt.doAfterTextChanged(((EditText)v.findViewById(R.id.et_endTime)), editable -> {
            String text = editable != null ? editable.toString() : "";
            ((TextView)v.findViewById(R.id.tv_time)).setText(finalStartTime + " - " + text);

            return Unit.INSTANCE;
        });
        TextViewKt.doAfterTextChanged(((EditText)v.findViewById(R.id.et_title)), editable -> {
            String text = editable != null ? editable.toString().trim() : "";
            if (text.isEmpty()) {
                text = "Unnamed Meeting";
            }
            ((TextView)v.findViewById(R.id.tv_title)).setText(text);

            return Unit.INSTANCE;
        });
        v.findViewById(R.id.iv_remark).setVisibility(View.GONE);
        TextViewKt.doAfterTextChanged(((EditText)v.findViewById(R.id.et_remark)), editable -> {
            String text = editable != null ? editable.toString().trim() : "";
            v.findViewById(R.id.iv_remark).setVisibility(text.isEmpty() ? View.GONE : View.VISIBLE);
            ((TextView)v.findViewById(R.id.tv_remark)).setText(text);

            return Unit.INSTANCE;
        });

        v.findViewById(R.id.btn_cancel).setOnClickListener(view -> {
            String title = ((EditText) v.findViewById(R.id.et_title)).getText().toString().trim();
            String endTime = ((EditText) v.findViewById(R.id.et_endTime)).getText().toString().trim();
            String room = ((TextView) v.findViewById(R.id.tv_room)).getText().toString();
            String date = ((TextView) v.findViewById(R.id.tv_date)).getText().toString();
            String startTime = finalStartTime;
            String user = ((TextView) v.findViewById(R.id.tv_user)).getText().toString();
            String remark = ((EditText) v.findViewById(R.id.et_remark)).getText().toString().trim();

            cancelConfirmationPopup(room, date, startTime, endTime, title, user, remark);
        });
        v.findViewById(R.id.btn_submit).setOnClickListener(view -> {
            String title = ((EditText) v.findViewById(R.id.et_title)).getText().toString().trim();
            String endTime = ((EditText) v.findViewById(R.id.et_endTime)).getText().toString().trim();
            if (title.isEmpty()) {
                Toast.makeText(getActivity(), R.string.error_notitle, Toast.LENGTH_SHORT).show();
            } else if (endTime.isEmpty() ||
                    !Pattern.compile("^([01][0-9]|2[0-3]):[0-5][0-9]$").matcher(endTime).matches()) {
                Toast.makeText(getActivity(), R.string.error_invalidendtime, Toast.LENGTH_SHORT).show();
            } else if (Integer.parseInt(finalStartTime.replace(":", "")) >= Integer.parseInt(endTime.replace(":", ""))) {
                Toast.makeText(getActivity(), R.string.error_smallerendtime, Toast.LENGTH_SHORT).show();
            } else {
                String room = ((TextView) v.findViewById(R.id.tv_room)).getText().toString();
                String date = ((TextView) v.findViewById(R.id.tv_date)).getText().toString();
                String startTime = finalStartTime;
                String user = ((TextView) v.findViewById(R.id.tv_user)).getText().toString();
                String remark = ((EditText) v.findViewById(R.id.et_remark)).getText().toString().trim();

                submitConfirmationPopup(room, date, startTime, endTime, title, user, remark);
            }
        });


        return v;
    }

    private void submitConfirmationPopup(String room, String date, String startTime, String endTime, String title, String user, String remark) {
        StringBuilder popupMessage = new StringBuilder(getString(R.string.booking_confirm_message));
        popupMessage.append("\n\n");
        popupMessage.append("Room : " + room);
        popupMessage.append("\n");
        popupMessage.append("Date : " + date);
        popupMessage.append("\n");
        popupMessage.append("Start Time : " + startTime);
        popupMessage.append("\n");
        popupMessage.append("End Time : " + endTime);
        popupMessage.append("\n");
        popupMessage.append("Title : " + title);
        popupMessage.append("\n");
        popupMessage.append("User : " + user);
        popupMessage.append("\n");
        popupMessage.append("Remark : " + remark);

        new MaterialAlertDialogBuilder(getActivity())
                .setTitle(R.string.booking_confirm_title)
                .setMessage(popupMessage)
                .setPositiveButton("Send", (dialog, which) -> {
                    sendCompleted();
                    dialog.dismiss();
                })
                .setNegativeButton("Cancel", (dialog, which) -> {
                    dialog.dismiss();
                })
                .show();
    }
    private void cancelConfirmationPopup(String room, String date, String startTime, String endTime, String title, String user, String remark) {
        StringBuilder popupMessage = new StringBuilder(getString(R.string.booking_cancel_confirm_message));
        popupMessage.append("\n\n");
        popupMessage.append("Room : " + room);
        popupMessage.append("\n");
        popupMessage.append("Date : " + date);
        popupMessage.append("\n");
        popupMessage.append("Start Time : " + startTime);
        popupMessage.append("\n");
        popupMessage.append("End Time : " + endTime);
        popupMessage.append("\n");
        popupMessage.append("Title : " + title);
        popupMessage.append("\n");
        popupMessage.append("User : " + user);
        popupMessage.append("\n");
        popupMessage.append("Remark : " + remark);

        new MaterialAlertDialogBuilder(getActivity())
                .setTitle(R.string.booking_cancel_confirm_title)
                .setMessage(popupMessage)
                .setPositiveButton("Yes", (dialog, which) -> {
                    cancelCompleted();
                    dialog.dismiss();
                })
                .setNegativeButton("No", (dialog, which) -> {
                    dialog.dismiss();
                })
                .show();
    }

    public void sendCompleted() {
        Toast.makeText(getActivity(), R.string.booking_submit_successful, Toast.LENGTH_SHORT).show();

        BottomNavigationView bottomView = getActivity().findViewById(R.id.bottom_navigation);
        if (bottomView != null) {
            bottomView.setSelectedItemId(R.id.MyBookingFragment);
        }
        NavigationRailView leftView = getActivity().findViewById(R.id.left_navigation);
        if (leftView != null) {
            bottomView.setSelectedItemId(R.id.MyBookingFragment);
        }
    }

    public void cancelCompleted() {
        Toast.makeText(getActivity(), R.string.booking_cancel_successful, Toast.LENGTH_SHORT).show();

        BottomNavigationView bottomView = getActivity().findViewById(R.id.bottom_navigation);
        if (bottomView != null) {
            bottomView.setSelectedItemId(R.id.MyBookingFragment);
        }
        NavigationRailView leftView = getActivity().findViewById(R.id.left_navigation);
        if (leftView != null) {
            bottomView.setSelectedItemId(R.id.MyBookingFragment);
        }
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(BookingViewModel.class);
        // TODO: Use the ViewModel
    }



}