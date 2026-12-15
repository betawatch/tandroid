// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yi4 extends oa {
    public final /* synthetic */ zi4 d;

    public yi4(zi4 zi4Var) {
        this.d = zi4Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 8 || i == 7;
    }

    public final ig9 F() {
        return this.d.j1.getAdapter();
    }

    @Override // ig9
    public final int b() {
        return this.d.V1.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((dj4) this.d.V1.get(i)).a;
    }

    @Override // ig9
    public final void f() {
        F().f();
    }

    @Override // ig9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // ig9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // ig9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // ig9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // ig9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // ig9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        ArrayList arrayList = this.d.V1;
        dj4 dj4Var = (dj4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((dj4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((gj4) view).e(dj4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            mvb mvbVar = (mvb) view;
            if (i3 == 6) {
                mvbVar.setFixedSize(0);
                mvbVar.setText(dj4Var.d);
                return;
            } else {
                mvbVar.setFixedSize(12);
                mvbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        vi4 vi4Var = (vi4) view;
        vi4Var.a.setText(hi6.M0(2131751673, null));
        if (vi4Var.c != z) {
            vi4Var.c = z;
            vi4Var.setWillNotDraw(!z);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View mvbVar;
        zi4 zi4Var = this.d;
        if (i == 8) {
            mvbVar = new vi4(zi4Var.getContext());
            ezb.h(cyb.b5, null, mvbVar);
        } else if (i == 7) {
            xi4 xi4Var = new xi4(this, zi4Var.getContext(), zi4Var.a, zi4Var.P1.a);
            ezb.h(cyb.b5, null, xi4Var);
            mvbVar = xi4Var;
        } else if (i == 6 || i == 3) {
            mvbVar = new mvb(zi4Var.getContext());
            ezb.h(cyb.U6, null, mvbVar);
        } else {
            mvbVar = new kd(zi4Var, zi4Var.getContext());
        }
        return new nf9(mvbVar);
    }
}
