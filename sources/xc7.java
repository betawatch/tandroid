// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xc7 extends bd2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ bd7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc7(bd7 bd7Var, cv cvVar, k0c k0cVar) {
        super(null, cvVar, k0cVar);
        this.Y = bd7Var;
        this.W = -1;
    }

    @Override // bd2, qe3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        wc7 wc7Var = new wc7(this, (byte) 0);
        this.X = wc7Var;
        bm.g3(wc7Var);
        bd7 bd7Var = this.Y;
        if (bd7Var.W) {
            bd7Var.W = false;
            bm.g3(new wc7(this, (byte) 1));
        }
    }

    @Override // bd2
    public final void V() {
        hd7 hd7Var = this.Y.d0;
        bm.r(hd7Var.E);
        hd7Var.E.run();
        if (this.W == -1) {
            this.W = xw7.f(hd7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
            this.X = null;
        }
    }

    @Override // bd2, qe3, li9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        wc7 wc7Var = new wc7(this, (byte) 2);
        this.X = wc7Var;
        bm.g3(wc7Var);
    }
}
