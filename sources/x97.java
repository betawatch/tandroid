// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class x97 extends cc2 {
    public Runnable W;

    @Override // cc2, fd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        w97 w97Var = new w97(this, (byte) 0);
        this.W = w97Var;
        gl.d3(w97Var);
    }

    @Override // cc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        if (r11.a) {
            zd4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // cc2, fd3, hc9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
        }
        w97 w97Var = new w97(this, (byte) 1);
        this.W = w97Var;
        gl.d3(w97Var);
    }

    @Override // fd3
    public final void F() {
    }
}
