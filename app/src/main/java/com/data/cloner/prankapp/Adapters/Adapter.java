package com.data.cloner.prankapp.Adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.data.cloner.prankapp.ItemClickListener;
import com.data.cloner.prankapp.models.Model;
import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.favorite.AppPreference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class Adapter extends RecyclerView.Adapter<Adapter.ViewHolder> {
    Context context;
    ArrayList<Model> modelArrayList;
    List<Model> filteredUserDataList;
    public static final String ACTION_LIKE_IMAGE_CLICKED = "action_like_image_button";
    private int changedItemPosition;
    private boolean isLiked;
    ItemClickListener itemClickListener;
    int selectedPosition = -1;
    private AppPreference appPreferences;

    public Adapter(ArrayList<Model> modelArrayList, Context context, AppPreference appPreferences, ItemClickListener itemClickListener) {
        this.modelArrayList = modelArrayList;
        this.context = context;
        this.appPreferences = appPreferences;
        this.filteredUserDataList = modelArrayList;
        this.itemClickListener = itemClickListener;


    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View contactView = inflater.inflate(R.layout.item_contact, parent, false);

        // Return a new holder instance
        ViewHolder viewHolder = new ViewHolder(contactView);
        return viewHolder;
//        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.setViewData(modelArrayList.get(position), holder.getAdapterPosition());
        holder.categoryitemName.setText(filteredUserDataList.get(position).getCategoryName());
        holder.categoryItemImage.setImageResource(filteredUserDataList.get(position).getCategoryImage());

        holder.item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                itemClickListener.onClick(position, filteredUserDataList.get(position).getCategoryName());
                // update position
                selectedPosition = position;
                // notify
                notifyDataSetChanged();


            }
        });


    }

    @Override
    public int getItemCount() {
        return filteredUserDataList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView categoryitemName;
        ImageView categoryItemImage;
        private CheckBox likeCheckBox;
        ConstraintLayout item;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            categoryitemName = itemView.findViewById(R.id.itemName);
            categoryItemImage = itemView.findViewById(R.id.imView);
            likeCheckBox = itemView.findViewById(R.id.like_button_cb);
            item = itemView.findViewById(R.id.item);

        }

        public void setViewData(final Model story, final int adapterPosition) {
//            categoryitemName.setText(story.getCategoryName());

            if (story.getIsLiked() == 1) {
                likeCheckBox.setChecked(true);
                likeCheckBox.setButtonDrawable(null);
                likeCheckBox.setButtonDrawable(R.drawable.ic_baseline_favorite_24);
            }
            else {
                likeCheckBox.setChecked(false);
                likeCheckBox.setButtonDrawable(null);
                likeCheckBox.setBackgroundResource(R.drawable.ic_baseline_favorite_border_24);
            }
            likeCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    changedItemPosition = adapterPosition;
                    if (buttonView.isPressed()) {
                        if (isChecked) {
                            isLiked = true;
                            updateLikes();
                            appPreferences.saveFavouriteCard(story);
                            likeCheckBox.setButtonDrawable(null);
                            likeCheckBox.setButtonDrawable(R.drawable.ic_baseline_favorite_24);
                            Toast.makeText(context, "Saved", Toast.LENGTH_SHORT).show();
                        } else {
                            isLiked = false;
                            updateLikes();
                            appPreferences.deleteCard(story.getCategoryName());
                            likeCheckBox.setButtonDrawable(null);
//                            likeCheckBox.setButtonDrawable(R.drawable.ic_baseline_favorite_border_24);
                            likeCheckBox.setBackgroundResource(R.drawable.ic_baseline_favorite_border_24);

                            Toast.makeText(context, "Removed", Toast.LENGTH_SHORT).show();
                            notifyItemRemoved(changedItemPosition);
                            notifyItemRangeChanged(changedItemPosition, modelArrayList.size());
                            notifyDataSetChanged();

                        }
                    }
                }
            });
        }
    }

    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence charSequence) {

                String Key = charSequence.toString();

                if (Key.isEmpty()) {
                    filteredUserDataList = modelArrayList;
                } else {
                    List<Model> lstFiltered = new ArrayList<>();
                    for (Model row : modelArrayList) {
                        if ((row.getCategoryName().toLowerCase().contains(Key.toLowerCase()))) {
                            lstFiltered.add(row);
                            Log.i("rowData", "performFiltering: row data  " + row.getCategoryName().toLowerCase(Locale.ROOT));
                            Log.i("rowData", "performFiltering: key data  " + Key.toLowerCase());
                            Log.i("rowData", "performFiltering: List data  " + lstFiltered.size());

                        }
                    }
                    filteredUserDataList = lstFiltered;
                }


                FilterResults filterResults = new FilterResults();
                filterResults.values = filteredUserDataList;


                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
                filteredUserDataList = ((List<Model>) filterResults.values);
                notifyDataSetChanged();
            }

        };
    }

    public void updateLikes() {
        if (isLiked && modelArrayList.get(changedItemPosition).getIsLiked() == 0) {
            modelArrayList.get(changedItemPosition).setIsLiked(1);
            notifyItemChanged(changedItemPosition, ACTION_LIKE_IMAGE_CLICKED);
        } else if (!isLiked && modelArrayList.get(changedItemPosition).getIsLiked() == 1) {
            modelArrayList.get(changedItemPosition).setIsLiked(0);
            notifyItemChanged(changedItemPosition, ACTION_LIKE_IMAGE_CLICKED);
        }
    }
}
