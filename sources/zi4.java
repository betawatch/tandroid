// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zi4 extends oa {
    public final /* synthetic */ aj4 d;

    public zi4(aj4 aj4Var) {
        this.d = aj4Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 8 || i == 7;
    }

    public final jg9 F() {
        return this.d.j1.getAdapter();
    }

    @Override // jg9
    public final int b() {
        return this.d.V1.size();
    }

    @Override // jg9
    public final int d(int i) {
        return ((ej4) this.d.V1.get(i)).a;
    }

    @Override // jg9
    public final void f() {
        F().f();
    }

    @Override // jg9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // jg9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // jg9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // jg9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // jg9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // jg9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        ArrayList arrayList = this.d.V1;
        ej4 ej4Var = (ej4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((ej4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((hj4) view).e(ej4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            ovb ovbVar = (ovb) view;
            if (i3 == 6) {
                ovbVar.setFixedSize(0);
                ovbVar.setText(ej4Var.d);
                return;
            } else {
                ovbVar.setFixedSize(12);
                ovbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        wi4 wi4Var = (wi4) view;
        wi4Var.a.setText(ii6.M0(2131751673, null));
        if (wi4Var.c != z) {
            wi4Var.c = z;
            wi4Var.setWillNotDraw(!z);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View ovbVar;
        aj4 aj4Var = this.d;
        if (i == 8) {
            ovbVar = new wi4(aj4Var.getContext());
            gzb.h(eyb.b5, null, ovbVar);
        } else if (i == 7) {
            yi4 yi4Var = new yi4(this, aj4Var.getContext(), aj4Var.a, aj4Var.P1.a);
            gzb.h(eyb.b5, null, yi4Var);
            ovbVar = yi4Var;
        } else if (i == 6 || i == 3) {
            ovbVar = new ovb(aj4Var.getContext());
            gzb.h(eyb.U6, null, ovbVar);
        } else {
            ovbVar = new kd(aj4Var, aj4Var.getContext());
        }
        return new of9(ovbVar);
    }
}
