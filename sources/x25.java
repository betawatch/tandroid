// default package

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class x25 extends y25 {
    public static final Object d = new Object();
    public static final x25 e = new x25();
    public nc4 c;

    public static AlertDialog e(Activity activity, int i, ddd dddVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(zcd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = zcd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, dddVar);
        }
        String a = zcd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", nm9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ir4) {
                js4 u = ((ir4) activity).u();
                tkb tkbVar = new tkb();
                x1f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                tkbVar.B0 = alertDialog;
                tkbVar.C0 = onCancelListener;
                tkbVar.y0 = false;
                tkbVar.z0 = true;
                u.getClass();
                ud0 ud0Var = new ud0(u);
                ud0Var.o = true;
                ud0Var.f(0, tkbVar, str);
                ud0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        z54 z54Var = new z54();
        x1f.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        z54Var.a = alertDialog;
        z54Var.b = onCancelListener;
        z54Var.show(fragmentManager, str);
    }

    @Override // y25
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // y25
    public final int b(Context context) {
        return super.c(context, y25.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new ddd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, i66 i66Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new ddd(super.a(i, activity, "d"), i66Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", nf4.o(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new vcd(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? zcd.f(context, "common_google_play_services_resolution_required_title") : zcd.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? zcd.e(context, "common_google_play_services_resolution_required_text", zcd.d(context)) : zcd.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        x1f.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        bs7 bs7Var = new bs7(context, null);
        bs7Var.t = true;
        bs7Var.f(16, true);
        bs7Var.e = bs7.c(f);
        wr7 wr7Var = new wr7((byte) 0);
        wr7Var.f = bs7.c(e2);
        bs7Var.i(wr7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = boe.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            boe.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            bs7Var.F.icon = i3;
            bs7Var.j = 2;
            if (boe.a(context)) {
                bs7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                bs7Var.g = pendingIntent;
            }
        } else {
            bs7Var.F.icon = R.drawable.stat_sys_warning;
            bs7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            bs7Var.F.when = System.currentTimeMillis();
            bs7Var.g = pendingIntent;
            bs7Var.d(e2);
        }
        if (q1f.a()) {
            x1f.k(q1f.a());
            synchronized (d) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            bs7Var.y = "com.google.android.gms.availability";
        }
        Notification b = bs7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            r35.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}
