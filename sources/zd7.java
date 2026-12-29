// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zd7 extends rc2 {
    public Runnable W;

    @Override // rc2, re3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        yd7 yd7Var = new yd7(this, (byte) 0);
        this.W = yd7Var;
        nm.h3(yd7Var);
    }

    @Override // rc2
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        if (z21.a) {
            ug4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // rc2, re3, lh9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
        }
        yd7 yd7Var = new yd7(this, (byte) 1);
        this.W = yd7Var;
        nm.h3(yd7Var);
    }

    @Override // re3
    public final void F() {
    }
}
