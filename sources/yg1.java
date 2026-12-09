// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yg1 extends zc2 {
    public int W;
    public ct0 X;
    public final /* synthetic */ hh1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg1(hh1 hh1Var, hf9 hf9Var, iwb iwbVar) {
        super(null, hf9Var, iwbVar);
        this.Y = hh1Var;
        this.W = -1;
    }

    @Override // zc2, je3
    public final void N() {
        super.N();
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
        }
        ct0 ct0Var2 = new ct0(this, (byte) 28);
        this.X = ct0Var2;
        bm.f3(ct0Var2);
    }

    @Override // zc2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(hh1.S0, this.W, false);
        }
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
            this.X = null;
        }
        if (o21.a) {
            mf4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
