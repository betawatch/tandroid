// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zc7 extends cd2 {
    public Runnable W;

    @Override // cd2, ve3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        yc7 yc7Var = new yc7(this, (byte) 0);
        this.W = yc7Var;
        bm.f3(yc7Var);
    }

    @Override // cd2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            bg4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // cd2, ve3, ng9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        yc7 yc7Var = new yc7(this, (byte) 1);
        this.W = yc7Var;
        bm.f3(yc7Var);
    }

    @Override // ve3
    public final void F() {
    }
}
