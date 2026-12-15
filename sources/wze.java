// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class wze {
    public static void a() {
        SharedPreferences.Editor edit = mj7.e1().edit();
        for (xm5 xm5Var : xm5.values()) {
            edit.remove(xm5Var.a);
        }
        edit.apply();
    }
}
