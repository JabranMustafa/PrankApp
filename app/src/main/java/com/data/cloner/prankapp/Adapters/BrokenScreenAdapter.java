package com.data.cloner.prankapp.Adapters;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.service.ForegroundService;
import com.data.cloner.prankapp.models.ModelBrokenScreen;

import java.util.List;

public class BrokenScreenAdapter extends RecyclerView.Adapter<BrokenScreenAdapter.ViewHolder> {
    List<ModelBrokenScreen> modelBrokenScreenList;
    Context context;
    String value;
    int i;
    String finalValue;
    String pos;
    public BrokenScreenAdapter(List<ModelBrokenScreen> modelBrokenScreenList, Context context) {
        this.modelBrokenScreenList = modelBrokenScreenList;
        this.context = context;
    }

    @NonNull
    @Override
    public BrokenScreenAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View contactView = inflater.inflate(R.layout.broken_screen_items, parent, false);

        // Return a new holder instance
        BrokenScreenAdapter.ViewHolder viewHolder = new ViewHolder(contactView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull BrokenScreenAdapter.ViewHolder holder, int position) {

        holder.imageView.setImageResource(modelBrokenScreenList.get(position).getImageView());
        holder.textView.setText(modelBrokenScreenList.get(position).getText());

      holder.imageView.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View view) {
              checkOverlayPermission();
              if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                  // check if the user has already granted
                  // the Draw over other apps permission
                  if (Settings.canDrawOverlays(context)) {
                      // start the service based on the android version
                      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                          Intent intent = new Intent(context, ForegroundService.class);
                          intent.putExtra("overlayBrokenScreen2",modelBrokenScreenList.get(position).getText());
                          context.startForegroundService(intent);
                          ((Activity)context).finishAffinity();
                          //                    startForegroundService(new Intent(this, ChargingService.class));
                      } else {
                          Intent intent = new Intent(context, ForegroundService.class);
                          intent.putExtra("overlayBrokenScreen2", modelBrokenScreenList.get(position).getText());
                          context.startService(intent);
                          ((Activity)context).finishAffinity();
                      }
                  }
              } else {
                  Intent intent = new Intent(context, ForegroundService.class);
                  intent.putExtra("overlayBrokenScreen2", modelBrokenScreenList.get(position).getText());
                  context.startService(intent);
                  ((Activity)context).finishAffinity();
              }
//              Intent intent = new Intent(context, AnimalPrankActivity.class);
//              intent.putExtra("position",modelBrokenScreenList.get(position).getText());
//              context.startActivity(intent);
          }
      });
    }

    @Override
    public int getItemCount() {
        return modelBrokenScreenList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView=itemView.findViewById(R.id.brokenScreenText);
            imageView = itemView.findViewById(R.id.brokenScreenItem);
        }
    }
    public void checkOverlayPermission(){

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(context)) {
                new AlertDialog.Builder(context)
                        .setTitle("Permission")
                        .setMessage("This feature need overlay permission please allow the permission")

                        // Specifying a listener allows you to take an action before dismissing the dialog.
                        // The dialog is automatically dismissed when a dialog button is clicked.
                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                // Continue with delete operation
                                Intent myIntent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION);
                                context.startActivity(myIntent);
                            }
                        })

                        // A null listener allows the button to dismiss the dialog and take no further action.
//                        .setNegativeButton(android.R.string.no, null)
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .show();
                // send user to the device settings

            }
        }
    }

}
