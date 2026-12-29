// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v9 implements ea6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ s9 b;
    public final /* synthetic */ u9 c;
    public final /* synthetic */ gs2 d;

    public v9(gs2 gs2Var, String str, s9 s9Var, u9 u9Var) {
        this.d = gs2Var;
        this.a = str;
        this.b = s9Var;
        this.c = u9Var;
    }

    @Override // ea6
    public final void b(ha6 ha6Var, x96 x96Var) {
        boolean equals = x96.ON_START.equals(x96Var);
        String str = this.a;
        gs2 gs2Var = this.d;
        if (!equals) {
            if (x96.ON_STOP.equals(x96Var)) {
                gs2Var.e.remove(str);
                return;
            } else {
                if (x96.ON_DESTROY.equals(x96Var)) {
                    gs2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = gs2Var.e;
        Bundle bundle = gs2Var.g;
        HashMap hashMap2 = gs2Var.f;
        s9 s9Var = this.b;
        u9 u9Var = this.c;
        hashMap.put(str, new x9(s9Var, u9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            s9Var.v(obj);
        }
        r9 r9Var = (r9) bundle.getParcelable(str);
        if (r9Var != null) {
            bundle.remove(str);
            s9Var.v(u9Var.a(r9Var.b, r9Var.a));
        }
    }
}
