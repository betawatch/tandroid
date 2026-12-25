// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x9 implements hg6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ u9 b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ av2 d;

    public x9(av2 av2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = av2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override // hg6
    public final void b(kg6 kg6Var, ag6 ag6Var) {
        boolean equals = ag6.ON_START.equals(ag6Var);
        String str = this.a;
        av2 av2Var = this.d;
        if (!equals) {
            if (ag6.ON_STOP.equals(ag6Var)) {
                av2Var.e.remove(str);
                return;
            } else {
                if (ag6.ON_DESTROY.equals(ag6Var)) {
                    av2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = av2Var.e;
        Bundle bundle = av2Var.g;
        HashMap hashMap2 = av2Var.f;
        u9 u9Var = this.b;
        w9 w9Var = this.c;
        hashMap.put(str, new z9(u9Var, w9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            u9Var.q(obj);
        }
        t9 t9Var = (t9) bundle.getParcelable(str);
        if (t9Var != null) {
            bundle.remove(str);
            u9Var.q(w9Var.a(t9Var.b, t9Var.a));
        }
    }
}
