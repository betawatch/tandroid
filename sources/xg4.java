// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xg4 extends ka {
    public final /* synthetic */ yg4 d;

    public xg4(yg4 yg4Var) {
        this.d = yg4Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 8 || i == 7;
    }

    public final bc9 F() {
        return this.d.j1.getAdapter();
    }

    @Override // bc9
    public final int b() {
        return this.d.V1.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((ch4) this.d.V1.get(i)).a;
    }

    @Override // bc9
    public final void f() {
        F().f();
    }

    @Override // bc9
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override // bc9
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override // bc9
    public final void l(int i, int i2) {
        F().l(i + 1, i2);
    }

    @Override // bc9
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override // bc9
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override // bc9
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        ArrayList arrayList = this.d.V1;
        ch4 ch4Var = (ch4) arrayList.get(i);
        int i4 = i + 1;
        boolean z = (i4 >= arrayList.size() || (i2 = ((ch4) arrayList.get(i4)).a) == 3 || i2 == 6) ? false : true;
        if (i3 == 7) {
            ((gh4) view).e(ch4Var.m, z);
            return;
        }
        if (i3 == 6 || i3 == 3) {
            lqb lqbVar = (lqb) view;
            if (i3 == 6) {
                lqbVar.setFixedSize(0);
                lqbVar.setText(ch4Var.d);
                return;
            } else {
                lqbVar.setFixedSize(12);
                lqbVar.setText("");
                return;
            }
        }
        if (i3 == 0 || i3 != 8) {
            return;
        }
        tg4 tg4Var = (tg4) view;
        tg4Var.a.setText(ve6.M0(2131751671, null));
        if (tg4Var.c != z) {
            tg4Var.c = z;
            tg4Var.setWillNotDraw(!z);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View lqbVar;
        yg4 yg4Var = this.d;
        if (i == 8) {
            lqbVar = new tg4(yg4Var.getContext());
            aub.h(ctb.h5, null, lqbVar);
        } else if (i == 7) {
            wg4 wg4Var = new wg4(this, yg4Var.getContext(), yg4Var.a, yg4Var.P1.a);
            aub.h(ctb.h5, null, wg4Var);
            lqbVar = wg4Var;
        } else if (i == 6 || i == 3) {
            lqbVar = new lqb(yg4Var.getContext());
            aub.h(ctb.a7, null, lqbVar);
        } else {
            lqbVar = new yc(yg4Var, yg4Var.getContext());
        }
        return new db9(lqbVar);
    }
}
