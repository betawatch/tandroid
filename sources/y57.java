// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y57 extends t99 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ tm0 d;
    public final /* synthetic */ n10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ cz7 h;

    public y57(cz7 cz7Var, Context context, tm0 tm0Var, n10 n10Var, boolean z) {
        this.h = cz7Var;
        this.c = context;
        this.d = tm0Var;
        this.e = n10Var;
        this.f = z;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((s67) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        k67 d;
        cz7 cz7Var = this.h;
        ArrayList arrayList = cz7Var.u0;
        s67 s67Var = (s67) arrayList.get((arrayList.size() - 1) - i);
        View view = xa9Var.a;
        if (!(view instanceof bd2)) {
            if (view instanceof dm1) {
                ((dm1) view).setMessageObject(s67Var);
                return;
            }
            return;
        }
        bd2 bd2Var = (bd2) view;
        n67 n67Var = cz7Var.v0;
        if (n67Var == null || (d = n67Var.d(s67Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        n67 n67Var2 = cz7Var.v0;
        bd2Var.z3(s67Var, n67Var2, n67Var2 != null, z, false, false);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        a67 a67Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new e99(new w57(this, context, a67Var));
        }
        x57 x57Var = new x57(this, context, aec.t0, a67Var);
        x57Var.f6 = true;
        return new e99(x57Var);
    }
}
