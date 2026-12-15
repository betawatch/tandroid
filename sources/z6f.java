// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class z6f {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, zmc zmcVar) {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = eyb.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eyb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = bm.V2(ii6.M0(2131746951, null));
                        alertDialog$Builder.j(ii6.M0(2131746942, null), new jf(activity, (byte) 3));
                        alertDialog$Builder.g(ii6.M0(2131751731, null), null);
                        alertDialog$Builder.a.show();
                        zmcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new pf8(strArr2, activity, zmcVar, (byte) 1));
                return;
            }
        }
        zmcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, zmc zmcVar) {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                zmcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = eyb.F5;
                alertDialog$Builder.l(i, 72, eyb.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = bm.V2(ii6.M0(i2, null));
                alertDialog$Builder.j(ii6.M0(2131746942, null), new jf(activity, (byte) 2));
                alertDialog$Builder.g(ii6.M0(2131751731, null), null);
                alertDialog$Builder.a.show();
                zmcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new pf8(strArr2, activity, zmcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = bm.X(a.b);
        }
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static void e(String[] strArr, zmc zmcVar) {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        ov7[] ov7VarArr = new ov7[1];
        ov7VarArr[0] = new qf8(i, zmcVar, ov7VarArr);
        sv7.e().a(ov7VarArr[0], sv7.u5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
