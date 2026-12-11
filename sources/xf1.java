// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xf1 extends xe9 {
    public final /* synthetic */ eg1 c;

    public xf1(eg1 eg1Var) {
        this.c = eg1Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 4;
    }

    @Override // df9
    public final int b() {
        eg1 eg1Var = this.c;
        ye9 ye9Var = eg1Var.b;
        ArrayList arrayList = eg1Var.w;
        if (ye9Var != null) {
            ArrayList arrayList2 = ye9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                ye9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                eg1Var.b.L2.add(Long.valueOf(am.x2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        return i != b() - 1 ? 4 : 2;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        eg1 eg1Var = this.c;
        long j = eg1Var.y;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            ((yk5) view).setText(jh6.M0(i == 0 ? j != 0 ? 2131752960 : 2131745148 : 2131743216, null));
            return;
        }
        if (i2 == 2) {
            ((rtb) view).setText(jh6.M0(j != 0 ? 2131752912 : 2131743215, null));
            return;
        }
        if (i2 == 3) {
            eg1Var.n = true;
            yf1 yf1Var = (yf1) view;
            eg1Var.E = yf1Var;
            yf1Var.a.setText(eg1Var.r);
            eg1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) eg1Var.w.get(i - 4);
        ag1 ag1Var = (ag1) view;
        if (tL_username.editable) {
            eg1Var.F = ag1Var;
        } else if (eg1Var.F == ag1Var) {
            eg1Var.F = null;
        }
        ag1Var.a(tL_username, i < b() - 2, false, eg1Var.y);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        eg1 eg1Var = this.c;
        if (i == 0) {
            return new ie9(new yk5(eg1Var.getParentActivity()));
        }
        if (i == 1) {
            dg1 dg1Var = new dg1(eg1Var, eg1Var.getParentActivity());
            dg1Var.setTag(-33024);
            return new ie9(dg1Var);
        }
        if (i == 2) {
            return new ie9(new rtb(eg1Var.getParentActivity()));
        }
        if (i == 3) {
            return new ie9(new yf1(eg1Var, eg1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new ie9(new wf1(this, eg1Var.getParentActivity(), eg1Var.getResourceProvider()));
    }
}
