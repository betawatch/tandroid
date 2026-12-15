// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class x9 implements s96 {
    public final /* synthetic */ String a;
    public final /* synthetic */ u9 b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ us2 d;

    public x9(us2 us2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = us2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override // s96
    public final void b(v96 v96Var, l96 l96Var) {
        boolean equals = l96.ON_START.equals(l96Var);
        String str = this.a;
        us2 us2Var = this.d;
        if (!equals) {
            if (l96.ON_STOP.equals(l96Var)) {
                us2Var.e.remove(str);
                return;
            } else {
                if (l96.ON_DESTROY.equals(l96Var)) {
                    us2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = us2Var.e;
        Bundle bundle = us2Var.g;
        HashMap hashMap2 = us2Var.f;
        u9 u9Var = this.b;
        w9 w9Var = this.c;
        hashMap.put(str, new z9(u9Var, w9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            u9Var.g(obj);
        }
        t9 t9Var = (t9) bundle.getParcelable(str);
        if (t9Var != null) {
            bundle.remove(str);
            u9Var.g(w9Var.a(t9Var.b, t9Var.a));
        }
    }
}
