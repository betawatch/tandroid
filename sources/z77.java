// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class z77 extends lc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ qm0 d;
    public final /* synthetic */ l10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ t18 h;

    public z77(t18 t18Var, Context context, qm0 qm0Var, l10 l10Var, boolean z) {
        this.h = t18Var;
        this.c = context;
        this.d = qm0Var;
        this.e = l10Var;
        this.f = z;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((t87) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        l87 d;
        t18 t18Var = this.h;
        ArrayList arrayList = t18Var.u0;
        t87 t87Var = (t87) arrayList.get((arrayList.size() - 1) - i);
        View view = pd9Var.a;
        if (!(view instanceof ld2)) {
            if (view instanceof em1) {
                ((em1) view).setMessageObject(t87Var);
                return;
            }
            return;
        }
        ld2 ld2Var = (ld2) view;
        o87 o87Var = t18Var.v0;
        if (o87Var == null || (d = o87Var.d(t87Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        o87 o87Var2 = t18Var.v0;
        ld2Var.z3(t87Var, o87Var2, o87Var2 != null, z, false, false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        b87 b87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new wb9(new x77(this, context, b87Var));
        }
        y77 y77Var = new y77(this, context, ygc.t0, b87Var);
        y77Var.i6 = true;
        return new wb9(y77Var);
    }
}
