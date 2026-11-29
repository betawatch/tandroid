// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xh4 extends t99 {
    public final /* synthetic */ fi4 c;

    public xh4(fi4 fi4Var) {
        this.c = fi4Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        fi4 fi4Var = this.c;
        ArrayList arrayList = fi4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!fi4Var.O ? 1 : 0);
    }

    @Override // aa9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        if (xa9Var.f == 0) {
            xg3 xg3Var = (xg3) xa9Var.a;
            fi4 fi4Var = this.c;
            s67 s67Var = (s67) fi4Var.f.get(i);
            xg3Var.P = fi4Var.q0;
            xg3Var.f0(s67.B0(s67Var.k), s67Var, s67Var.k.date, false, false);
            xg3Var.t2 = i != b() - 1;
            xg3Var.getViewTreeObserver().addOnPreDrawListener(new t42(this, xg3Var, s67Var, xg3Var.getMessage() != null && xg3Var.getMessage().e1() == s67Var.e1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [h75] */
    /* JADX WARN: Type inference failed for: r4v4, types: [xl4] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        um3 um3Var;
        ?? r2;
        if (i == 0) {
            um3Var = new um3((byte) 1, viewGroup.getContext(), true);
        } else {
            if (i != 3) {
                r2 = new h75(viewGroup.getContext(), null);
                r2.setText(nd6.M0(2131745452, null));
                return ow6.h(r2, r2, -1, -2);
            }
            ?? xl4Var = new xl4(viewGroup.getContext(), null);
            xl4Var.setIsSingleCell(true);
            xl4Var.setViewType(1);
            um3Var = xl4Var;
        }
        r2 = um3Var;
        return ow6.h(r2, r2, -1, -2);
    }
}
