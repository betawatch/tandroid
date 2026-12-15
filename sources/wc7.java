// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wc7 extends cd2 {
    public Runnable W;

    @Override // cd2, ve3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        vc7 vc7Var = new vc7(this, (byte) 0);
        this.W = vc7Var;
        bm.f3(vc7Var);
    }

    @Override // cd2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            zf4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // cd2, ve3, kg9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        vc7 vc7Var = new vc7(this, (byte) 1);
        this.W = vc7Var;
        bm.f3(vc7Var);
    }

    @Override // ve3
    public final void F() {
    }
}
