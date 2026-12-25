// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ybf {
    public static void a() {
        SharedPreferences.Editor edit = cq7.g1().edit();
        for (us5 us5Var : us5.values()) {
            edit.remove(us5Var.a);
        }
        edit.apply();
    }
}
