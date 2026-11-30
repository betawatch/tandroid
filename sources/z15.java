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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class z15 extends a25 {
    public static final Object d = new Object();
    public static final z15 e = new z15();
    public sb4 c;

    public static AlertDialog e(Activity activity, int i, zbd zbdVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(vbd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = vbd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, zbdVar);
        }
        String a = vbd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", jl9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof mq4) {
                nr4 u = ((mq4) activity).u();
                njb njbVar = new njb();
                r0f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                njbVar.B0 = alertDialog;
                njbVar.C0 = onCancelListener;
                njbVar.y0 = false;
                njbVar.z0 = true;
                u.getClass();
                kd0 kd0Var = new kd0(u);
                kd0Var.o = true;
                kd0Var.f(0, njbVar, str);
                kd0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        e54 e54Var = new e54();
        r0f.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        e54Var.a = alertDialog;
        e54Var.b = onCancelListener;
        e54Var.show(fragmentManager, str);
    }

    @Override // a25
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // a25
    public final int b(Context context) {
        return super.c(context, a25.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new zbd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, l56 l56Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new zbd(super.a(i, activity, "d"), l56Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", se4.o(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new rbd(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? vbd.f(context, "common_google_play_services_resolution_required_title") : vbd.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? vbd.e(context, "common_google_play_services_resolution_required_text", vbd.d(context)) : vbd.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        r0f.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        yq7 yq7Var = new yq7(context, null);
        yq7Var.t = true;
        yq7Var.f(16, true);
        yq7Var.e = yq7.c(f);
        tq7 tq7Var = new tq7((byte) 0);
        tq7Var.f = yq7.c(e2);
        yq7Var.i(tq7Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = xme.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            xme.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            yq7Var.F.icon = i3;
            yq7Var.j = 2;
            if (xme.a(context)) {
                yq7Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                yq7Var.g = pendingIntent;
            }
        } else {
            yq7Var.F.icon = R.drawable.stat_sys_warning;
            yq7Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            yq7Var.F.when = System.currentTimeMillis();
            yq7Var.g = pendingIntent;
            yq7Var.d(e2);
        }
        if (m0f.a()) {
            r0f.k(m0f.a());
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
            yq7Var.y = "com.google.android.gms.availability";
        }
        Notification b = yq7Var.b();
        if (i == 1 || i == 2 || i == 3) {
            u25.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}
