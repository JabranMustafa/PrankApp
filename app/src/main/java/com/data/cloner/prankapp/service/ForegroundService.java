package com.data.cloner.prankapp.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import com.data.cloner.prankapp.AppClass;
import com.data.cloner.prankapp.R;
import com.data.cloner.prankapp.windowManager.Window1;
import com.data.cloner.prankapp.windowManager.Window2;
import com.data.cloner.prankapp.windowManager.Window3;
import com.data.cloner.prankapp.windowManager.Window4;
import com.data.cloner.prankapp.windowManager.Window5;
import com.data.cloner.prankapp.windowManager.Window6;
import com.data.cloner.prankapp.windowManager.WindowCakroach;
import com.data.cloner.prankapp.windowManager.WindowMagarmash;
import com.data.cloner.prankapp.windowManager.WindowSnake;
import com.data.cloner.prankapp.windowManager.WindowSpider;

public class ForegroundService extends Service {
    Window1 window;
    Window2 window2;
    Window3 window3;
    Window4 window4;
    Window5 window5;
    Window6 window6;
    WindowCakroach windowCakroach;
    WindowMagarmash windowMagarmash;
    WindowSnake windowSnake;
    WindowSpider windowSpider;
    final Handler handler = new Handler(Looper.getMainLooper());

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        window = new Window1(this);
        window2 = new Window2(this);
        window3 = new Window3(this);
        window4 = new Window4(this);
        window5 = new Window5(this);
        window6 = new Window6(this);
        windowCakroach = new WindowCakroach(this);
        windowMagarmash = new WindowMagarmash(this);
        windowSpider = new WindowSpider(this);
        windowSnake = new WindowSnake(this);

    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String snake = intent.getStringExtra("snake1");
        String spider = intent.getStringExtra("spider1");
        String cakroach = intent.getStringExtra("cakroach1");
        String magarmash = intent.getStringExtra("magarmash1");
        String pos = intent.getStringExtra("overlayBrokenScreen2");
        Log.i("values1","snake is :" +snake);
        Log.i("values1","spider is :" +spider);
        Log.i("values1","cakroach is :" +cakroach);
        Log.i("values1","magarmash is :" +magarmash);
        if (snake!=null){
            handler.postDelayed(() -> windowSnake.open(), 1000);
        }else if (spider!=null){
            handler.postDelayed(() -> windowSpider.open(), 1000);
        }else if (cakroach!=null){
            handler.postDelayed(() -> windowCakroach.open(), 1000);
        }else if (magarmash!=null){
            handler.postDelayed(() -> windowMagarmash.open(), 1000);
        }
        if (pos!=null) {
           switch (pos) {
               case "Screen One":
                   handler.postDelayed(() -> window.open(), 1000);
                   break;
               case "Screen Two":
                   handler.postDelayed(() -> window2.open(), 1000);
                   break;
               case "Screen Three":
                   handler.postDelayed(() -> window3.open(), 1000);
                   break;
               case "Screen Four":
                   handler.postDelayed(() -> window4.open(), 1000);
                   break;
               case "Screen Five":
                   handler.postDelayed(() -> window5.open(), 1000);
                   break;
               case "Screen Six":
                   handler.postDelayed(() -> window6.open(), 1000);
                   break;

           }
       }


//        String pos = intent.getStringExtra("snake1");
//        String pos2 = intent.getStringExtra("overlayBrokenScreen2");
//        if (pos2 != null) {
//            windowSnake.open();
//        }
//       if (pos!=null) {
//           switch (pos) {
//           /*    case "Screen One":
//                   handler.postDelayed(() -> window.open(), 5000);
//                   break;
//               case "Screen Two":
//                   handler.postDelayed(() -> window2.open(), 5000);
//                   break;
//               case "Screen Three":
//                   handler.postDelayed(() -> window3.open(), 5000);
//                   break;
//               case "Screen Four":
//                   handler.postDelayed(() -> window4.open(), 5000);
//                   break;
//               case "Screen Five":
//                   handler.postDelayed(() -> window5.open(), 5000);
//                   break;
//               case "Screen Six":
//                   handler.postDelayed(() -> window6.open(), 5000);
//                   break;*/
//               case "snake1":
//                   windowSnake.open();
////                   handler.postDelayed(() -> windowSnake.open(), 5000);
//                   break;
//           /*    case "magarmash":
//                   handler.postDelayed(() -> windowMagarmash.open(), 5000);
//                   break;
//               case "cakroach":
//                   handler.postDelayed(() -> windowCakroach.open(), 5000);
//                   break;
//               case "spider":
//                   handler.postDelayed(() -> windowSpider.open(), 5000);
//                   break;*/
//           }
//       }
        /*  else*/
//        if (pos2 != null) {
//            switch (pos2) {
//             /*  case "Screen One":
//                   handler.postDelayed(() -> window.open(), 15000);
//                   break;
//               case "Screen Two":
//                   handler.postDelayed(() -> window2.open(), 15000);
//                   break;
//               case "Screen Three":
//                   handler.postDelayed(() -> window3.open(), 15000);
//                   break;
//               case "Screen Four":
//                   handler.postDelayed(() -> window4.open(), 15000);
//                   break;
//               case "Screen Five":
//                   handler.postDelayed(() -> window5.open(), 15000);
//                   break;
//               case "Screen Six":
//                   handler.postDelayed(() -> window6.open(), 15000);
//                   break;*/
//             /*  case "snake1":
//                   handler.postDelayed(() -> windowSnake.open(), 15000);
//                   break;*/
//             /*  case "magarmash":
//                   handler.postDelayed(() -> windowMagarmash.open(), 15000);
//                   break;
//               case "cakroach":
//                   handler.postDelayed(() -> windowCakroach.open(), 15000);
//                   break;
//               case "spider":
//                   handler.postDelayed(() -> windowSpider.open(), 15000);
//                   break;*/
//            }
//        }
//        final Intent mainIntent = new Intent(AppClass.getAppContext(), StartActivity.class);
//        final PendingIntent pReceiverIntent = PendingIntent.getActivity(AppClass.getAppContext(), 1, mainIntent, PendingIntent.FLAG_IMMUTABLE);

        final Intent killIntent = new Intent(AppClass.getAppContext(), ForegroundService.class);
        killIntent.setAction(AppClass.ACTION_STOP);
        final PendingIntent pKill = PendingIntent.getService(AppClass.getAppContext(), 1, killIntent, PendingIntent.FLAG_IMMUTABLE);

        final Notification.Builder builder = new Notification.Builder(AppClass.getAppContext())
                .setSmallIcon(R.drawable.icpon)
                .setOngoing(true)
                .setContentTitle("Prank")
                .setContentText("Do prank with other")
//                .setContentIntent(pReceiverIntent)
                .addAction(R.drawable.icpon, "Stop", pKill);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification notification = new NotificationCompat.Builder(this, AppClass.CHANNEL_ID_2)
                    .setSmallIcon(R.drawable.icpon)
                    .setOngoing(true)
                    .setContentTitle("Prank")
                    .setContentText("Do prank with other")
//                    .addAction(R.mipmap.ic_launcher, "Stop", pKill)
//                    .setContentIntent(pReceiverIntent)
                    .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                    .build();
            startForeground(1, notification);
        } else {
            final Notification notification = builder.build();
            startForeground(1, notification);
        }
        return START_REDELIVER_INTENT;
//     return START_STICKY;
    }

    @Override
    public void onDestroy() {
        window.close();
        window2.close();
        window3.close();
        window4.close();
        window5.close();
        window6.close();
        windowSpider.close();
        windowSnake.close();
        windowCakroach.close();
        windowMagarmash.close();
        Toast.makeText(this, "Service Stopped", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean stopService(Intent name) {

        stopForeground(true);
        stopSelf();
        final NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        notificationManager.cancel(1);
        return super.stopService(name);
    }
}
