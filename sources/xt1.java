// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xt1 extends gf2 {
    public Runnable W;
    public final /* synthetic */ yx1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt1(yx1 yx1Var, yx1 yx1Var2, vt1 vt1Var, h8c h8cVar) {
        super(yx1Var2, vt1Var, h8cVar);
        this.X = yx1Var;
    }

    @Override // th3
    public final void F() {
        yx1 yx1Var = this.X;
        if (yx1Var.pa == -1) {
            yx1Var.pa = yx1Var.getNotificationCenter().p(yx1.de, yx1Var.pa, false);
        }
    }

    @Override // gf2, th3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        wt1 wt1Var = new wt1(this, (byte) 0);
        this.W = wt1Var;
        cn.g3(wt1Var);
    }

    @Override // gf2
    public final void W() {
        yx1 yx1Var = this.X;
        yx1Var.pa = yx1Var.getNotificationCenter().p(yx1.de, yx1Var.pa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        if (g41.a) {
            tk4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = yx1Var.e0.getAdjustPanLayoutHelper().h;
        cn.r(o1Var);
        o1Var.run();
        g02 g02Var = yx1Var.e0.P4;
        cn.r(g02Var);
        g02Var.run();
    }

    @Override // gf2, th3, ep9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
        }
        wt1 wt1Var = new wt1(this, (byte) 1);
        this.W = wt1Var;
        cn.g3(wt1Var);
    }
}
