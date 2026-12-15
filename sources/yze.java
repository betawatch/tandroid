// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class yze {
    public static void a() {
        SharedPreferences.Editor edit = oj7.e1().edit();
        for (zm5 zm5Var : zm5.values()) {
            edit.remove(zm5Var.a);
        }
        edit.apply();
    }
}
