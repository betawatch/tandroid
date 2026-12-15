// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xi1 extends cg9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ yxb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ zi1 f;

    public xi1(zi1 zi1Var, Activity activity, yxb yxbVar, int i) {
        this.f = zi1Var;
        this.c = activity;
        this.d = yxbVar;
        this.e = i;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override // ig9
    public final int b() {
        bj7 bj7Var = lj7.s1(this.e).H3;
        if (bj7Var == null) {
            return 0;
        }
        return bj7Var.c.size();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        yi1 yi1Var = (yi1) eh9Var.a;
        ezb.h(cyb.X5, this.d, yi1Var);
        boolean z = i == this.f.e;
        yi1Var.s = z;
        yi1Var.w.f(z, true);
        yi1Var.invalidate();
        bj7 bj7Var = lj7.s1(this.e).H3;
        if (bj7Var != null) {
            ArrayList arrayList = bj7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            yi1Var.a((aj7) arrayList.get(i));
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        return new nf9(new yi1(this.f, this.c));
    }
}
