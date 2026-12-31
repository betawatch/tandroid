// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x9 implements t66 {
    public final /* synthetic */ String a;
    public final /* synthetic */ u9 b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ qq2 d;

    public x9(qq2 qq2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = qq2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override // t66
    public final void b(w66 w66Var, m66 m66Var) {
        boolean equals = m66.ON_START.equals(m66Var);
        String str = this.a;
        qq2 qq2Var = this.d;
        if (!equals) {
            if (m66.ON_STOP.equals(m66Var)) {
                qq2Var.e.remove(str);
                return;
            } else {
                if (m66.ON_DESTROY.equals(m66Var)) {
                    qq2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = qq2Var.e;
        Bundle bundle = qq2Var.g;
        HashMap hashMap2 = qq2Var.f;
        u9 u9Var = this.b;
        w9 w9Var = this.c;
        hashMap.put(str, new z9(u9Var, w9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            u9Var.v(obj);
        }
        t9 t9Var = (t9) bundle.getParcelable(str);
        if (t9Var != null) {
            bundle.remove(str);
            u9Var.v(w9Var.a(t9Var.b, t9Var.a));
        }
    }
}
