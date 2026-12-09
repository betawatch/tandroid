// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zf1 extends gf9 {
    public final /* synthetic */ gg1 c;

    public zf1(gg1 gg1Var) {
        this.c = gg1Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 4;
    }

    @Override // mf9
    public final int b() {
        gg1 gg1Var = this.c;
        hf9 hf9Var = gg1Var.b;
        ArrayList arrayList = gg1Var.w;
        if (hf9Var != null) {
            ArrayList arrayList2 = hf9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                hf9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                gg1Var.b.L2.add(Long.valueOf(bm.x2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // mf9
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

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        gg1 gg1Var = this.c;
        long j = gg1Var.y;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            ((zk5) view).setText(kh6.M0(i == 0 ? j != 0 ? 2131752959 : 2131745162 : 2131743230, null));
            return;
        }
        if (i2 == 2) {
            ((wtb) view).setText(kh6.M0(j != 0 ? 2131752911 : 2131743229, null));
            return;
        }
        if (i2 == 3) {
            gg1Var.n = true;
            ag1 ag1Var = (ag1) view;
            gg1Var.E = ag1Var;
            ag1Var.a.setText(gg1Var.r);
            gg1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) gg1Var.w.get(i - 4);
        cg1 cg1Var = (cg1) view;
        if (tL_username.editable) {
            gg1Var.F = cg1Var;
        } else if (gg1Var.F == cg1Var) {
            gg1Var.F = null;
        }
        cg1Var.a(tL_username, i < b() - 2, false, gg1Var.y);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        gg1 gg1Var = this.c;
        if (i == 0) {
            return new re9(new zk5(gg1Var.getParentActivity()));
        }
        if (i == 1) {
            fg1 fg1Var = new fg1(gg1Var, gg1Var.getParentActivity());
            fg1Var.setTag(-33024);
            return new re9(fg1Var);
        }
        if (i == 2) {
            return new re9(new wtb(gg1Var.getParentActivity()));
        }
        if (i == 3) {
            return new re9(new ag1(gg1Var, gg1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new re9(new yf1(this, gg1Var.getParentActivity(), gg1Var.getResourceProvider()));
    }
}
