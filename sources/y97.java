// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y97 extends cc2 {
    public Runnable W;

    @Override // cc2, fd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        x97 x97Var = new x97(this, (byte) 0);
        this.W = x97Var;
        gl.d3(x97Var);
    }

    @Override // cc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        if (r11.a) {
            ae4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // cc2, fd3, gc9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
        }
        x97 x97Var = new x97(this, (byte) 1);
        this.W = x97Var;
        gl.d3(x97Var);
    }

    @Override // fd3
    public final void F() {
    }
}
