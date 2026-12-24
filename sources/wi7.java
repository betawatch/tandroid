// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wi7 extends gf2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ aj7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi7(aj7 aj7Var, ew ewVar, h8c h8cVar) {
        super(null, ewVar, h8cVar);
        this.Y = aj7Var;
        this.W = -1;
    }

    @Override // gf2, th3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
        }
        vi7 vi7Var = new vi7(this, (byte) 0);
        this.X = vi7Var;
        cn.g3(vi7Var);
        aj7 aj7Var = this.Y;
        if (aj7Var.c0) {
            aj7Var.c0 = false;
            cn.g3(new vi7(this, (byte) 1));
        }
    }

    @Override // gf2
    public final void W() {
        gj7 gj7Var = this.Y.g0;
        cn.r(gj7Var.H);
        gj7Var.H.run();
        if (this.W == -1) {
            this.W = j38.f(gj7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
            this.X = null;
        }
    }

    @Override // gf2, th3, ep9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
        }
        vi7 vi7Var = new vi7(this, (byte) 2);
        this.X = vi7Var;
        cn.g3(vi7Var);
    }
}
