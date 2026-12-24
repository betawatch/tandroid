// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo0 implements bk, qya, fa2, v64 {
    public final /* synthetic */ hp0 a;

    public /* synthetic */ zo0(hp0 hp0Var) {
        this.a = hp0Var;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        hp0 hp0Var = this.a;
        hp0Var.d2 = i * 1000;
        hp0Var.b1(false, true);
    }

    @Override // qya
    public final void l(int i) {
        hp0 hp0Var = this.a;
        int i2 = hp0Var.Y1;
        int i3 = wo0.w;
        if (i2 == 2) {
            hp0Var.e2 = i;
        } else {
            hp0Var.f2 = i;
        }
        hp0Var.h2.a.c(hp0Var.W0(), true);
        if (hp0Var.Y1 == 3) {
            hp0Var.b1(true, true);
        } else {
            hp0Var.b1(false, false);
        }
        rn0 rn0Var = hp0Var.X1;
        int W0 = hp0Var.W0();
        for (int i4 = 0; i4 < rn0Var.f.getChildCount(); i4++) {
            View childAt = rn0Var.f.getChildAt(i4);
            if (childAt instanceof hrb) {
                jo joVar = ((hrb) childAt).r;
                String G = W0 <= 0 ? "" : wi6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                joVar.a();
                joVar.c(G, true, true);
            }
            if (childAt instanceof ga2) {
                ga2 ga2Var = (ga2) childAt;
                int F = rn0Var.F(ga2Var.getChat());
                boolean V = bf2.V(ga2Var.x);
                if (ga2Var.y) {
                    ga2Var.setSubtitle(F >= 1 ? wi6.G(F, V ? "Subscribers" : "Members", new Object[0]) : wi6.M0(V ? 2131751346 : 2131754872, null));
                } else {
                    ga2Var.setSubtitle(wi6.G(W0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        rn0Var.g(8);
        rn0Var.m(rn0Var.e.size() - 12, 12);
    }

    @Override // qya
    public final void p() {
    }
}
