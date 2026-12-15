// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xi1 extends zf9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ rxb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ zi1 f;

    public xi1(zi1 zi1Var, Activity activity, rxb rxbVar, int i) {
        this.f = zi1Var;
        this.c = activity;
        this.d = rxbVar;
        this.e = i;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        yi7 yi7Var = ij7.s1(this.e).H3;
        if (yi7Var == null) {
            return 0;
        }
        return yi7Var.c.size();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        yi1 yi1Var = (yi1) bh9Var.a;
        xyb.h(vxb.X5, this.d, yi1Var);
        boolean z = i == this.f.e;
        yi1Var.s = z;
        yi1Var.w.f(z, true);
        yi1Var.invalidate();
        yi7 yi7Var = ij7.s1(this.e).H3;
        if (yi7Var != null) {
            ArrayList arrayList = yi7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            yi1Var.a((xi7) arrayList.get(i));
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new kf9(new yi1(this.f, this.c));
    }
}
