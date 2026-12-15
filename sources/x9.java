// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class x9 implements x96 {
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

    @Override // x96
    public final void b(aa6 aa6Var, q96 q96Var) {
        boolean equals = q96.ON_START.equals(q96Var);
        String str = this.a;
        us2 us2Var = this.d;
        if (!equals) {
            if (q96.ON_STOP.equals(q96Var)) {
                us2Var.e.remove(str);
                return;
            } else {
                if (q96.ON_DESTROY.equals(q96Var)) {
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
