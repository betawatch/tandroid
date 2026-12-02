// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yr1 extends pc2 {
    public Runnable W;
    public final /* synthetic */ bw1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr1(bw1 bw1Var, bw1 bw1Var2, wr1 wr1Var, stb stbVar) {
        super(bw1Var2, wr1Var, stbVar);
        this.X = bw1Var;
    }

    @Override // yd3
    public final void F() {
        bw1 bw1Var = this.X;
        if (bw1Var.ga == -1) {
            bw1Var.ga = bw1Var.getNotificationCenter().p(bw1.Kd, bw1Var.ga, false);
        }
    }

    @Override // pc2, yd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        xr1 xr1Var = new xr1(this, (byte) 1);
        this.W = xr1Var;
        ol.d3(xr1Var);
    }

    @Override // pc2
    public final void V() {
        bw1 bw1Var = this.X;
        bw1Var.ga = bw1Var.getNotificationCenter().p(bw1.Kd, bw1Var.ga, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        if (d21.a) {
            ve4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = bw1Var.a0.getAdjustPanLayoutHelper().h;
        ol.r(p1Var);
        p1Var.run();
        fy1 fy1Var = bw1Var.a0.M4;
        ol.r(fy1Var);
        fy1Var.run();
    }

    @Override // pc2, yd3, xc9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
        }
        xr1 xr1Var = new xr1(this, (byte) 0);
        this.W = xr1Var;
        ol.d3(xr1Var);
    }
}
