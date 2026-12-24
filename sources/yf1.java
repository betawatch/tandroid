// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yf1 extends ai9 {
    public final /* synthetic */ fg1 c;

    public yf1(fg1 fg1Var) {
        this.c = fg1Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 4;
    }

    @Override // gi9
    public final int b() {
        fg1 fg1Var = this.c;
        bi9 bi9Var = fg1Var.b;
        ArrayList arrayList = fg1Var.w;
        if (bi9Var != null) {
            ArrayList arrayList2 = bi9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                bi9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                fg1Var.b.L2.add(Long.valueOf(bm.y2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // gi9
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

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        fg1 fg1Var = this.c;
        long j = fg1Var.y;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            ((jm5) view).setText(wi6.M0(i == 0 ? j != 0 ? 2131752960 : 2131745082 : 2131743119, null));
            return;
        }
        if (i2 == 2) {
            ((wxb) view).setText(wi6.M0(j != 0 ? 2131752912 : 2131743118, null));
            return;
        }
        if (i2 == 3) {
            fg1Var.n = true;
            zf1 zf1Var = (zf1) view;
            fg1Var.E = zf1Var;
            zf1Var.a.setText(fg1Var.r);
            fg1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) fg1Var.w.get(i - 4);
        bg1 bg1Var = (bg1) view;
        if (tL_username.editable) {
            fg1Var.F = bg1Var;
        } else if (fg1Var.F == bg1Var) {
            fg1Var.F = null;
        }
        bg1Var.a(tL_username, i < b() - 2, false, fg1Var.y);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        fg1 fg1Var = this.c;
        if (i == 0) {
            return new lh9(new jm5(fg1Var.getParentActivity()));
        }
        if (i == 1) {
            eg1 eg1Var = new eg1(fg1Var, fg1Var.getParentActivity());
            eg1Var.setTag(-33024);
            return new lh9(eg1Var);
        }
        if (i == 2) {
            return new lh9(new wxb(fg1Var.getParentActivity()));
        }
        if (i == 3) {
            return new lh9(new zf1(fg1Var, fg1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new lh9(new xf1(this, fg1Var.getParentActivity(), fg1Var.getResourceProvider()));
    }
}
