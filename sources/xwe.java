// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class xwe {
    public static void a() {
        SharedPreferences.Editor edit = kh7.e1().edit();
        for (qk5 qk5Var : qk5.values()) {
            edit.remove(qk5Var.a);
        }
        edit.apply();
    }
}
