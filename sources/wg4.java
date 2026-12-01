// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wg4 extends ka {
    public final /* synthetic */ xg4 d;

    public wg4(xg4 xg4Var) {
        this.d = xg4Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 8 || i == 7;
    }

    public final cc9 F() {
        return this.d.j1.getAdapter();
    }

    @Override // cc9
    public final int b() {
        return this.d.V1.size();
    }

    @Override // cc9
    public final int d(int i) {
        return ((bh4) this.d.V1.get(i)).a;
    }

    @Override // cc9
    public final void f() {
        F().f();
    }

    @Override // cc9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // cc9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // cc9
    public final void l(int i, int i2) {
        F().l(i + 1, i2);
    }

    @Override // cc9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // cc9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // cc9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        ArrayList arrayList = this.d.V1;
        bh4 bh4Var = (bh4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((bh4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((fh4) view).e(bh4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            nqb nqbVar = (nqb) view;
            if (i3 == 6) {
                nqbVar.setFixedSize(0);
                nqbVar.setText(bh4Var.d);
                return;
            } else {
                nqbVar.setFixedSize(12);
                nqbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        sg4 sg4Var = (sg4) view;
        sg4Var.a.setText(ue6.M0(2131751671, null));
        if (sg4Var.c != z) {
            sg4Var.c = z;
            sg4Var.setWillNotDraw(!z);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View nqbVar;
        xg4 xg4Var = this.d;
        if (i == 8) {
            nqbVar = new sg4(xg4Var.getContext());
            cub.h(etb.h5, null, nqbVar);
        } else if (i == 7) {
            vg4 vg4Var = new vg4(this, xg4Var.getContext(), xg4Var.a, xg4Var.P1.a);
            cub.h(etb.h5, null, vg4Var);
            nqbVar = vg4Var;
        } else if (i == 6 || i == 3) {
            nqbVar = new nqb(xg4Var.getContext());
            cub.h(etb.a7, null, nqbVar);
        } else {
            nqbVar = new yc(xg4Var, xg4Var.getContext());
        }
        return new eb9(nqbVar);
    }
}
