// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x9 implements o46 {
    public final /* synthetic */ String a;
    public final /* synthetic */ u9 b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ up2 d;

    public x9(up2 up2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = up2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override // o46
    public final void b(r46 r46Var, h46 h46Var) {
        boolean equals = h46.ON_START.equals(h46Var);
        String str = this.a;
        up2 up2Var = this.d;
        if (!equals) {
            if (h46.ON_STOP.equals(h46Var)) {
                up2Var.e.remove(str);
                return;
            } else {
                if (h46.ON_DESTROY.equals(h46Var)) {
                    up2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = up2Var.e;
        Bundle bundle = up2Var.g;
        HashMap hashMap2 = up2Var.f;
        u9 u9Var = this.b;
        w9 w9Var = this.c;
        hashMap.put(str, new z9(u9Var, w9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            u9Var.H(obj);
        }
        t9 t9Var = (t9) bundle.getParcelable(str);
        if (t9Var != null) {
            bundle.remove(str);
            u9Var.H(w9Var.a(t9Var.b, t9Var.a));
        }
    }
}
