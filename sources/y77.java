// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y77 extends kc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ qm0 d;
    public final /* synthetic */ l10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ s18 h;

    public y77(s18 s18Var, Context context, qm0 qm0Var, l10 l10Var, boolean z) {
        this.h = s18Var;
        this.c = context;
        this.d = qm0Var;
        this.e = l10Var;
        this.f = z;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // rc9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((s87) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        boolean z;
        k87 d;
        s18 s18Var = this.h;
        ArrayList arrayList = s18Var.u0;
        s87 s87Var = (s87) arrayList.get((arrayList.size() - 1) - i);
        View view = od9Var.a;
        if (!(view instanceof ld2)) {
            if (view instanceof em1) {
                ((em1) view).setMessageObject(s87Var);
                return;
            }
            return;
        }
        ld2 ld2Var = (ld2) view;
        n87 n87Var = s18Var.v0;
        if (n87Var == null || (d = n87Var.d(s87Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        n87 n87Var2 = s18Var.v0;
        ld2Var.z3(s87Var, n87Var2, n87Var2 != null, z, false, false);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        a87 a87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new vb9(new w77(this, context, a87Var));
        }
        x77 x77Var = new x77(this, context, xgc.t0, a87Var);
        x77Var.i6 = true;
        return new vb9(x77Var);
    }
}
