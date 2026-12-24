// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xg1 extends bd2 {
    public int W;
    public ys0 X;
    public final /* synthetic */ fh1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg1(fh1 fh1Var, bi9 bi9Var, k0c k0cVar) {
        super(null, bi9Var, k0cVar);
        this.Y = fh1Var;
        this.W = -1;
    }

    @Override // bd2, qe3
    public final void N() {
        super.N();
        ys0 ys0Var = this.X;
        if (ys0Var != null) {
            bm.r(ys0Var);
        }
        ys0 ys0Var2 = new ys0(this, (byte) 26);
        this.X = ys0Var2;
        bm.g3(ys0Var2);
    }

    @Override // bd2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(fh1.S0, this.W, false);
        }
        ys0 ys0Var = this.X;
        if (ys0Var != null) {
            bm.r(ys0Var);
            this.X = null;
        }
        if (l21.a) {
            zf4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
