// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wi1 extends gf9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ iwb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ yi1 f;

    public wi1(yi1 yi1Var, Activity activity, iwb iwbVar, int i) {
        this.f = yi1Var;
        this.c = activity;
        this.d = iwbVar;
        this.e = i;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        oi7 oi7Var = xi7.s1(this.e).H3;
        if (oi7Var == null) {
            return 0;
        }
        return oi7Var.c.size();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        xi1 xi1Var = (xi1) ig9Var.a;
        lxb.h(nwb.d6, this.d, xi1Var);
        boolean z = i == this.f.e;
        xi1Var.s = z;
        xi1Var.w.f(z, true);
        xi1Var.invalidate();
        oi7 oi7Var = xi7.s1(this.e).H3;
        if (oi7Var != null) {
            ArrayList arrayList = oi7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            xi1Var.a((ni7) arrayList.get(i));
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new re9(new xi1(this.f, this.c));
    }
}
