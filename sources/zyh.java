// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class zyh {
    public static void a() {
        SharedPreferences.Editor edit = gg7.g1().edit();
        for (yj5 yj5Var : yj5.values()) {
            edit.remove(yj5Var.a);
        }
        edit.apply();
    }
}
