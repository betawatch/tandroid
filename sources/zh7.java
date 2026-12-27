// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zh7 extends xe2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ di7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh7(di7 di7Var, cw cwVar, bqd bqdVar) {
        super(null, cwVar, bqdVar);
        this.Y = di7Var;
        this.W = -1;
    }

    @Override // xe2, kh3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            an.r(runnable);
        }
        yh7 yh7Var = new yh7(this, (byte) 0);
        this.X = yh7Var;
        an.h3(yh7Var);
        di7 di7Var = this.Y;
        if (di7Var.c0) {
            di7Var.c0 = false;
            an.h3(new yh7(this, (byte) 1));
        }
    }

    @Override // xe2
    public final void W() {
        ji7 ji7Var = this.Y.g0;
        an.r(ji7Var.H);
        ji7Var.H.run();
        if (this.W == -1) {
            this.W = q28.f(ji7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            an.r(runnable);
            this.X = null;
        }
    }

    @Override // xe2, kh3, zn9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            an.r(runnable);
        }
        yh7 yh7Var = new yh7(this, (byte) 2);
        this.X = yh7Var;
        an.h3(yh7Var);
    }
}
