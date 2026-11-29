// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class wye {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hm.W(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, rfc rfcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hm.W(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = brb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, brb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = hm.S2(nd6.M0(2131747004, null));
                        alertDialog$Builder.j(nd6.M0(2131746995, null), new pf(activity, (byte) 3));
                        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
                        alertDialog$Builder.a.show();
                        rfcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new h98(strArr2, activity, rfcVar, (byte) 1));
                return;
            }
        }
        rfcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, rfc rfcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hm.W(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                rfcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = brb.L5;
                alertDialog$Builder.l(i, 72, brb.w0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = hm.S2(nd6.M0(i2, null));
                alertDialog$Builder.j(nd6.M0(2131746995, null), new pf(activity, (byte) 2));
                alertDialog$Builder.g(nd6.M0(2131751705, null), null);
                alertDialog$Builder.a.show();
                rfcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new h98(strArr2, activity, rfcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = hm.W(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, rfc rfcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hm.W(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        kp7[] kp7VarArr = new kp7[1];
        kp7VarArr[0] = new i98(i, rfcVar, kp7VarArr);
        op7.e().a(kp7VarArr[0], op7.s5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hm.W(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
