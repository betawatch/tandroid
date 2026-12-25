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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zb5 extends ac5 {
    public static final Object d = new Object();
    public static final zb5 e = new zb5();
    public fj4 c;

    public static AlertDialog e(Activity activity, int i, eud eudVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(aud.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = aud.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, eudVar);
        }
        String a = aud.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", bxb.i(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof fy4) {
                gz4 s = ((fy4) activity).s();
                syb sybVar = new syb();
                rjf.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                sybVar.E0 = alertDialog;
                sybVar.F0 = onCancelListener;
                sybVar.B0 = false;
                sybVar.C0 = true;
                s.getClass();
                eg0 eg0Var = new eg0(s);
                eg0Var.o = true;
                eg0Var.f(0, sybVar, str);
                eg0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        sb4 sb4Var = new sb4();
        rjf.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        sb4Var.a = alertDialog;
        sb4Var.b = onCancelListener;
        sb4Var.show(fragmentManager, str);
    }

    @Override // ac5
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override // ac5
    public final int b(Context context) {
        return super.c(context, ac5.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new eud(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, ig6 ig6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new eud(super.a(i, activity, "d"), ig6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", pl4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new wtd(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String f = i == 6 ? aud.f(context, "common_google_play_services_resolution_required_title") : aud.a(context, i);
        if (f == null) {
            f = context.getResources().getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker);
        }
        String e2 = (i == 6 || i == 19) ? aud.e(context, "common_google_play_services_resolution_required_text", aud.d(context)) : aud.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        rjf.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        i38 i38Var = new i38(context, null);
        i38Var.t = true;
        i38Var.f(16, true);
        i38Var.e = i38.c(f);
        d38 d38Var = new d38((byte) 0);
        d38Var.f = i38.c(e2);
        i38Var.i(d38Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = q5f.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            q5f.a = bool;
        }
        boolean booleanValue = bool.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (booleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            i38Var.F.icon = i3;
            i38Var.j = 2;
            if (q5f.a(context)) {
                i38Var.a(org.telegram.messenger.beta.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(org.telegram.messenger.beta.R.string.common_open_on_phone));
            } else {
                i38Var.g = pendingIntent;
            }
        } else {
            i38Var.F.icon = R.drawable.stat_sys_warning;
            i38Var.k(resources.getString(org.telegram.messenger.beta.R.string.common_google_play_services_notification_ticker));
            i38Var.F.when = System.currentTimeMillis();
            i38Var.g = pendingIntent;
            i38Var.d(e2);
        }
        if (njf.a()) {
            rjf.k(njf.a());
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
            i38Var.y = "com.google.android.gms.availability";
        }
        Notification b = i38Var.b();
        if (i == 1 || i == 2 || i == 3) {
            uc5.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, b);
    }
}
