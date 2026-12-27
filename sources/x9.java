// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x9 implements ag6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ u9 b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ tu2 d;

    public x9(tu2 tu2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = tu2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override // ag6
    public final void b(dg6 dg6Var, tf6 tf6Var) {
        boolean equals = tf6.ON_START.equals(tf6Var);
        String str = this.a;
        tu2 tu2Var = this.d;
        if (!equals) {
            if (tf6.ON_STOP.equals(tf6Var)) {
                tu2Var.e.remove(str);
                return;
            } else {
                if (tf6.ON_DESTROY.equals(tf6Var)) {
                    tu2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = tu2Var.e;
        Bundle bundle = tu2Var.g;
        HashMap hashMap2 = tu2Var.f;
        u9 u9Var = this.b;
        w9 w9Var = this.c;
        hashMap.put(str, new z9(u9Var, w9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            u9Var.j(obj);
        }
        t9 t9Var = (t9) bundle.getParcelable(str);
        if (t9Var != null) {
            bundle.remove(str);
            u9Var.j(w9Var.a(t9Var.b, t9Var.a));
        }
    }
}
