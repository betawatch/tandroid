// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class vxe {
    public static void a() {
        SharedPreferences.Editor edit = xi7.e1().edit();
        for (am5 am5Var : am5.values()) {
            edit.remove(am5Var.a);
        }
        edit.apply();
    }
}
