// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wi4 extends oa {
    public final /* synthetic */ xi4 d;

    public wi4(xi4 xi4Var) {
        this.d = xi4Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 8 || i == 7;
    }

    public final fg9 F() {
        return this.d.j1.getAdapter();
    }

    @Override // fg9
    public final int b() {
        return this.d.V1.size();
    }

    @Override // fg9
    public final int d(int i) {
        return ((bj4) this.d.V1.get(i)).a;
    }

    @Override // fg9
    public final void f() {
        F().f();
    }

    @Override // fg9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // fg9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // fg9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // fg9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // fg9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // fg9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        ArrayList arrayList = this.d.V1;
        bj4 bj4Var = (bj4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((bj4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((ej4) view).e(bj4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            fvb fvbVar = (fvb) view;
            if (i3 == 6) {
                fvbVar.setFixedSize(0);
                fvbVar.setText(bj4Var.d);
                return;
            } else {
                fvbVar.setFixedSize(12);
                fvbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        ti4 ti4Var = (ti4) view;
        ti4Var.a.setText(fi6.M0(2131751673, null));
        if (ti4Var.c != z) {
            ti4Var.c = z;
            ti4Var.setWillNotDraw(!z);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View fvbVar;
        xi4 xi4Var = this.d;
        if (i == 8) {
            fvbVar = new ti4(xi4Var.getContext());
            xyb.h(vxb.b5, null, fvbVar);
        } else if (i == 7) {
            vi4 vi4Var = new vi4(this, xi4Var.getContext(), xi4Var.a, xi4Var.P1.a);
            xyb.h(vxb.b5, null, vi4Var);
            fvbVar = vi4Var;
        } else if (i == 6 || i == 3) {
            fvbVar = new fvb(xi4Var.getContext());
            xyb.h(vxb.U6, null, fvbVar);
        } else {
            fvbVar = new kd(xi4Var, xi4Var.getContext());
        }
        return new kf9(fvbVar);
    }
}
