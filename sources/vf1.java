// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vf1 extends be9 {
    public final /* synthetic */ cg1 c;

    public vf1(cg1 cg1Var) {
        this.c = cg1Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 4;
    }

    @Override // ie9
    public final int b() {
        cg1 cg1Var = this.c;
        ce9 ce9Var = cg1Var.b;
        ArrayList arrayList = cg1Var.w;
        if (ce9Var != null) {
            ArrayList arrayList2 = ce9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                ce9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                cg1Var.b.L2.add(Long.valueOf(ul.w2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // ie9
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

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        cg1 cg1Var = this.c;
        long j = cg1Var.y;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            ((vj5) view).setText(fg6.M0(i == 0 ? j != 0 ? 2131752959 : 2131745171 : 2131743239, null));
            return;
        }
        if (i2 == 2) {
            ((atb) view).setText(fg6.M0(j != 0 ? 2131752911 : 2131743238, null));
            return;
        }
        if (i2 == 3) {
            cg1Var.n = true;
            wf1 wf1Var = (wf1) view;
            cg1Var.E = wf1Var;
            wf1Var.a.setText(cg1Var.r);
            cg1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) cg1Var.w.get(i - 4);
        yf1 yf1Var = (yf1) view;
        if (tL_username.editable) {
            cg1Var.F = yf1Var;
        } else if (cg1Var.F == yf1Var) {
            cg1Var.F = null;
        }
        yf1Var.a(tL_username, i < b() - 2, false, cg1Var.y);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        cg1 cg1Var = this.c;
        if (i == 0) {
            return new md9(new vj5(cg1Var.getParentActivity()));
        }
        if (i == 1) {
            bg1 bg1Var = new bg1(cg1Var, cg1Var.getParentActivity());
            bg1Var.setTag(-33024);
            return new md9(bg1Var);
        }
        if (i == 2) {
            return new md9(new atb(cg1Var.getParentActivity()));
        }
        if (i == 3) {
            return new md9(new wf1(cg1Var, cg1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new md9(new uf1(this, cg1Var.getParentActivity(), cg1Var.getResourceProvider()));
    }
}
