// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class x9 implements ja6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ u9 b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ ss2 d;

    public x9(ss2 ss2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = ss2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override // ja6
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        boolean equals = ca6.ON_START.equals(ca6Var);
        String str = this.a;
        ss2 ss2Var = this.d;
        if (!equals) {
            if (ca6.ON_STOP.equals(ca6Var)) {
                ss2Var.e.remove(str);
                return;
            } else {
                if (ca6.ON_DESTROY.equals(ca6Var)) {
                    ss2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = ss2Var.e;
        Bundle bundle = ss2Var.g;
        HashMap hashMap2 = ss2Var.f;
        u9 u9Var = this.b;
        w9 w9Var = this.c;
        hashMap.put(str, new z9(u9Var, w9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            u9Var.i(obj);
        }
        t9 t9Var = (t9) bundle.getParcelable(str);
        if (t9Var != null) {
            bundle.remove(str);
            u9Var.i(w9Var.a(t9Var.b, t9Var.a));
        }
    }
}
