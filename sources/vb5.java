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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vb5 extends wb5 {
    public static final Object d = new Object();
    public static final vb5 e = new vb5();
    public zi4 c;

    public static AlertDialog e(Activity activity, int i, edf edfVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(adf.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = adf.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, edfVar);
        }
        String a = adf.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", uwb.i(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ay4) {
                bz4 t = ((ay4) activity).t();
                lyb lybVar = new lyb();
                t2h.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                lybVar.E0 = alertDialog;
                lybVar.F0 = onCancelListener;
                lybVar.B0 = false;
                lybVar.C0 = true;
                t.getClass();
                cg0 cg0Var = new cg0(t);
                cg0Var.o = true;
                cg0Var.f(0, lybVar, str);
                cg0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        nb4 nb4Var = new nb4();
        t2h.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        nb4Var.a = alertDialog;
        nb4Var.b = onCancelListener;
        nb4Var.show(fragmentManager, str);
    }

    @Override // wb5
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // wb5
    public final int b(Context context) {
        return super.c(context, wb5.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new edf(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, bg6 bg6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new edf(super.a(i, activity, "d"), bg6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", jl4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new wcf(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? adf.f(context, "common_google_play_services_resolution_required_title") : adf.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? adf.e(context, "common_google_play_services_resolution_required_text", adf.d(context)) : adf.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        t2h.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        d38 d38Var = new d38(context, null);
        d38Var.t = true;
        d38Var.f(16, true);
        d38Var.e = d38.c(f);
        y28 y28Var = new y28((byte) 0);
        y28Var.f = d38.c(e2);
        d38Var.i(y28Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = vog.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            vog.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            d38Var.F.icon = i3;
            d38Var.j = 2;
            if (vog.a(context)) {
                d38Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                d38Var.g = pendingIntent;
            }
        } else {
            d38Var.F.icon = R.drawable.stat_sys_warning;
            d38Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            d38Var.F.when = System.currentTimeMillis();
            d38Var.g = pendingIntent;
            d38Var.d(e2);
        }
        if (p2h.a()) {
            t2h.k(p2h.a());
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
            d38Var.y = "com.google.android.gms.availability";
        }
        Notification b = d38Var.b();
        if (i == 1 || i == 2 || i == 3) {
            qc5.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}
