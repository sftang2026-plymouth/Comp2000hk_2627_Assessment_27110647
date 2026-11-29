package uk.ac.plymouth.hkuspace.sosbooking;

import androidx.lifecycle.ViewModelProvider;

import android.graphics.Rect;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.function.Function;

public class MyBookingFragment extends Fragment {

    private MyBookingViewModel mViewModel;

    public static MyBookingFragment newInstance() {
        return new MyBookingFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_my_booking, container, false);



        return v;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        MyBookingAdapater myBookingAdapater = new MyBookingAdapater();
        myBookingAdapater.setListener((adapter, item, position) -> {
            Bundle b = new Bundle();
            b.putString("Date", item.getDate());
            b.putString("Room", item.getRoom());
            b.putString("Name", item.getUser());
            b.putString("Time", item.getStartTime());

            b.putString("Remark", item.getRemark());
            b.putString("Title", item.getTitle());
            b.putString("EndTime", item.getEndTime());
            b.putString("Status", item.getStatus());


            getParentFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_home_fragment, BookingFragment.class, b)
                    .addToBackStack(null)
                    .commit();
        });
        ((RecyclerView)getView().findViewById(R.id.rv_my_booking)).setAdapter(myBookingAdapater);
        ((RecyclerView)getView().findViewById(R.id.rv_my_booking)).addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);

                outRect.bottom = 40;
                outRect.left = 20;
                outRect.right = 20;
            }
        });

        mViewModel = new ViewModelProvider(this).get(MyBookingViewModel.class);
        mViewModel.getBookingItems().observe(getViewLifecycleOwner(), myBookingAdapater::setItems);
    }

    public static class MyBookingAdapater extends BaseAdapter<MyBookingViewModel.BookingItem, MyBookingViewHolder> {

        @Override
        protected int getLayoutResId(int viewType) {
            return R.layout.item_booking;
        }

        @Override
        protected Function<View, MyBookingViewHolder> viewHolderFactory() {
            return MyBookingViewHolder::new;
        }

        @Override
        protected void setItemToViewHolder(MyBookingViewHolder holder, int position, MyBookingViewModel.BookingItem item) {
            holder.tvTitle.setText(item.getTitle());
            holder.tvDateTime.setText(item.getDateTimeString());
            holder.tvRoom.setText(item.getRoom());
            holder.tvStatus.setText(item.getStatus());

        }
    }

    public static class MyBookingViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle;
        TextView tvDateTime;
        TextView tvRoom;
        TextView tvStatus;

        public MyBookingViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvDateTime = itemView.findViewById(R.id.tv_datetime);
            tvRoom = itemView.findViewById(R.id.tv_room);
            tvStatus = itemView.findViewById(R.id.tv_status);
        }
    }

}