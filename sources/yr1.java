// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yr1 extends pc2 {
    public Runnable W;
    public final /* synthetic */ bw1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr1(bw1 bw1Var, bw1 bw1Var2, wr1 wr1Var, hvb hvbVar) {
        super(bw1Var2, wr1Var, hvbVar);
        this.X = bw1Var;
    }

    @Override // yd3
    public final void F() {
        bw1 bw1Var = this.X;
        if (bw1Var.ga == -1) {
            bw1Var.ga = bw1Var.getNotificationCenter().p(bw1.Sd, bw1Var.ga, false);
        }
    }

    @Override // pc2, yd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        xr1 xr1Var = new xr1(this, (byte) 1);
        this.W = xr1Var;
        pl.e3(xr1Var);
    }

    @Override // pc2
    public final void V() {
        bw1 bw1Var = this.X;
        bw1Var.ga = bw1Var.getNotificationCenter().p(bw1.Sd, bw1Var.ga, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        if (e21.a) {
            ef4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = bw1Var.a0.getAdjustPanLayoutHelper().h;
        pl.r(p1Var);
        p1Var.run();
        fy1 fy1Var = bw1Var.a0.M4;
        pl.r(fy1Var);
        fy1Var.run();
    }

    @Override // pc2, yd3, de9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
        }
        xr1 xr1Var = new xr1(this, (byte) 0);
        this.W = xr1Var;
        pl.e3(xr1Var);
    }
}
