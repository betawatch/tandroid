// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class w9 implements w86 {
    public final /* synthetic */ String a;
    public final /* synthetic */ t9 b;
    public final /* synthetic */ v9 c;
    public final /* synthetic */ is2 d;

    public w9(is2 is2Var, String str, t9 t9Var, v9 v9Var) {
        this.d = is2Var;
        this.a = str;
        this.b = t9Var;
        this.c = v9Var;
    }

    @Override // w86
    public final void b(z86 z86Var, p86 p86Var) {
        boolean equals = p86.ON_START.equals(p86Var);
        String str = this.a;
        is2 is2Var = this.d;
        if (!equals) {
            if (p86.ON_STOP.equals(p86Var)) {
                is2Var.e.remove(str);
                return;
            } else {
                if (p86.ON_DESTROY.equals(p86Var)) {
                    is2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = is2Var.e;
        Bundle bundle = is2Var.g;
        HashMap hashMap2 = is2Var.f;
        t9 t9Var = this.b;
        v9 v9Var = this.c;
        hashMap.put(str, new y9(t9Var, v9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            t9Var.n(obj);
        }
        s9 s9Var = (s9) bundle.getParcelable(str);
        if (s9Var != null) {
            bundle.remove(str);
            t9Var.n(v9Var.a(s9Var.b, s9Var.a));
        }
    }
}
