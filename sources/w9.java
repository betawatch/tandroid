// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w9 implements r76 {
    public final /* synthetic */ String a;
    public final /* synthetic */ t9 b;
    public final /* synthetic */ v9 c;
    public final /* synthetic */ es2 d;

    public w9(es2 es2Var, String str, t9 t9Var, v9 v9Var) {
        this.d = es2Var;
        this.a = str;
        this.b = t9Var;
        this.c = v9Var;
    }

    @Override // r76
    public final void b(u76 u76Var, k76 k76Var) {
        boolean equals = k76.ON_START.equals(k76Var);
        String str = this.a;
        es2 es2Var = this.d;
        if (!equals) {
            if (k76.ON_STOP.equals(k76Var)) {
                es2Var.e.remove(str);
                return;
            } else {
                if (k76.ON_DESTROY.equals(k76Var)) {
                    es2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = es2Var.e;
        Bundle bundle = es2Var.g;
        HashMap hashMap2 = es2Var.f;
        t9 t9Var = this.b;
        v9 v9Var = this.c;
        hashMap.put(str, new y9(t9Var, v9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            t9Var.j(obj);
        }
        s9 s9Var = (s9) bundle.getParcelable(str);
        if (s9Var != null) {
            bundle.remove(str);
            t9Var.j(v9Var.a(s9Var.b, s9Var.a));
        }
    }
}
