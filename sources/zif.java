// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class zif {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, cxc cxcVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = d7c.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, d7c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.X = cn.W2(uo6.M0(2131746874, null));
                        alertDialog$Builder.j(uo6.M0(2131746865, null), new kg(activity, (byte) 3));
                        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                        cxcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new tm8(strArr2, activity, cxcVar, (byte) 1));
                return;
            }
        }
        cxcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, cxc cxcVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                cxcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = d7c.F5;
                alertDialog$Builder.l(i, 72, d7c.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.X = cn.W2(uo6.M0(i2, null));
                alertDialog$Builder.j(uo6.M0(2131746865, null), new kg(activity, (byte) 2));
                alertDialog$Builder.g(uo6.M0(2131751695, null), null);
                alertDialog$Builder.a.show();
                cxcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new tm8(strArr2, activity, cxcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = cn.X(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, cxc cxcVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        r28[] r28VarArr = new r28[1];
        r28VarArr[0] = new um8(i, cxcVar, r28VarArr);
        v28.e().a(r28VarArr[0], v28.y5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
