// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class yqh {
    public static void a() {
        SharedPreferences.Editor edit = mk7.g1().edit();
        for (cn5 cn5Var : cn5.values()) {
            edit.remove(cn5Var.a);
        }
        edit.apply();
    }
}
