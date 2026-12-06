// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo0 implements vj, mua, ba2, e64 {
    public final /* synthetic */ dp0 a;

    public /* synthetic */ vo0(dp0 dp0Var) {
        this.a = dp0Var;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        dp0 dp0Var = this.a;
        dp0Var.d2 = i * 1000;
        dp0Var.a1(false, true);
    }

    @Override // mua
    public final void j(int i) {
        dp0 dp0Var = this.a;
        int i2 = dp0Var.Y1;
        int i3 = so0.w;
        if (i2 == 2) {
            dp0Var.e2 = i;
        } else {
            dp0Var.f2 = i;
        }
        dp0Var.h2.a.c(dp0Var.V0(), true);
        if (dp0Var.Y1 == 3) {
            dp0Var.a1(true, true);
        } else {
            dp0Var.a1(false, false);
        }
        nn0 nn0Var = dp0Var.X1;
        int V0 = dp0Var.V0();
        for (int i4 = 0; i4 < nn0Var.f.getChildCount(); i4++) {
            View childAt = nn0Var.f.getChildAt(i4);
            if (childAt instanceof lmb) {
                ao aoVar = ((lmb) childAt).r;
                String G = V0 <= 0 ? "" : fg6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                aoVar.a();
                aoVar.c(G, true, true);
            }
            if (childAt instanceof ca2) {
                ca2 ca2Var = (ca2) childAt;
                int F = nn0Var.F(ca2Var.getChat());
                boolean V = se2.V(ca2Var.x);
                if (ca2Var.y) {
                    ca2Var.setSubtitle(F >= 1 ? fg6.G(F, V ? "Subscribers" : "Members", new Object[0]) : fg6.M0(V ? 2131751348 : 2131754872, null));
                } else {
                    ca2Var.setSubtitle(fg6.G(V0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        nn0Var.g(8);
        nn0Var.m(nn0Var.e.size() - 12, 12);
    }

    @Override // mua
    public final void n() {
    }
}
