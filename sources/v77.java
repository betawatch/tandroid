// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v77 extends ib2 {
    public Runnable W;

    @Override // ib2, ic3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        u77 u77Var = new u77(this, (byte) 0);
        this.W = u77Var;
        gl.d3(u77Var);
    }

    @Override // ib2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        if (g11.a) {
            yc4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // ib2, ic3, w99
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
        }
        u77 u77Var = new u77(this, (byte) 1);
        this.W = u77Var;
        gl.d3(u77Var);
    }

    @Override // ic3
    public final void F() {
    }
}
