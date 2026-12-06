// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zj4 extends be9 {
    public final /* synthetic */ gk4 c;

    public zj4(gk4 gk4Var) {
        this.c = gk4Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        gk4 gk4Var = this.c;
        ArrayList arrayList = gk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!gk4Var.O ? 1 : 0);
    }

    @Override // ie9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        if (ef9Var.f == 0) {
            sh3 sh3Var = (sh3) ef9Var.a;
            gk4 gk4Var = this.c;
            k97 k97Var = (k97) gk4Var.f.get(i);
            sh3Var.O = gk4Var.q0;
            sh3Var.e0(k97.B0(k97Var.k), k97Var, k97Var.k.date, false, false);
            sh3Var.s2 = i != b() - 1;
            sh3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, sh3Var, k97Var, sh3Var.getMessage() != null && sh3Var.getMessage().f1() == k97Var.f1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [w95] */
    /* JADX WARN: Type inference failed for: r4v4, types: [wn4] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        qn3 qn3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            qn3Var = new qn3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new w95(viewGroup.getContext(), null);
                r2.setText(fg6.M0(2131745429, null));
                return ez6.h(r2, r2, -1, -2);
            }
            ?? wn4Var = new wn4(viewGroup.getContext(), null);
            wn4Var.setIsSingleCell(true);
            wn4Var.setViewType(1);
            qn3Var = wn4Var;
        }
        r2 = qn3Var;
        return ez6.h(r2, r2, -1, -2);
    }
}
