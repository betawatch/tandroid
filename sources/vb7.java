// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vb7 extends cd2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ zb7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb7(zb7 zb7Var, cv cvVar, cyb cybVar) {
        super(null, cvVar, cybVar);
        this.Y = zb7Var;
        this.W = -1;
    }

    @Override // cd2, ve3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        ub7 ub7Var = new ub7(this, (byte) 0);
        this.X = ub7Var;
        bm.f3(ub7Var);
        zb7 zb7Var = this.Y;
        if (zb7Var.W) {
            zb7Var.W = false;
            bm.f3(new ub7(this, (byte) 1));
        }
    }

    @Override // cd2
    public final void V() {
        fc7 fc7Var = this.Y.d0;
        bm.r(fc7Var.E);
        fc7Var.E.run();
        if (this.W == -1) {
            this.W = uv7.f(fc7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
            this.X = null;
        }
    }

    @Override // cd2, ve3, qg9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        ub7 ub7Var = new ub7(this, (byte) 2);
        this.X = ub7Var;
        bm.f3(ub7Var);
    }
}
