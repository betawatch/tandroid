// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xi4 extends oa {
    public final /* synthetic */ yi4 d;

    public xi4(yi4 yi4Var) {
        this.d = yi4Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 8 || i == 7;
    }

    public final gi9 F() {
        return this.d.j1.getAdapter();
    }

    @Override // gi9
    public final int b() {
        return this.d.V1.size();
    }

    @Override // gi9
    public final int d(int i) {
        return ((cj4) this.d.V1.get(i)).a;
    }

    @Override // gi9
    public final void f() {
        F().f();
    }

    @Override // gi9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // gi9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // gi9
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
    }

    @Override // gi9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // gi9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // gi9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        ArrayList arrayList = this.d.V1;
        cj4 cj4Var = (cj4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((cj4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((ej4) view).e(cj4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            wxb wxbVar = (wxb) view;
            if (i3 == 6) {
                wxbVar.setFixedSize(0);
                wxbVar.setText(cj4Var.d);
                return;
            } else {
                wxbVar.setFixedSize(12);
                wxbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        ti4 ti4Var = (ti4) view;
        ti4Var.a.setText(wi6.M0(2131751670, null));
        if (ti4Var.c != z) {
            ti4Var.c = z;
            ti4Var.setWillNotDraw(!z);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wxbVar;
        yi4 yi4Var = this.d;
        if (i == 8) {
            wxbVar = new ti4(yi4Var.getContext());
            r1c.h(p0c.b5, null, wxbVar);
        } else if (i == 7) {
            wi4 wi4Var = new wi4(this, yi4Var.getContext(), yi4Var.a, yi4Var.P1.a);
            r1c.h(p0c.b5, null, wi4Var);
            wxbVar = wi4Var;
        } else if (i == 6 || i == 3) {
            wxbVar = new wxb(yi4Var.getContext());
            r1c.h(p0c.U6, null, wxbVar);
        } else {
            wxbVar = new kd(yi4Var, yi4Var.getContext());
        }
        return new lh9(wxbVar);
    }
}
