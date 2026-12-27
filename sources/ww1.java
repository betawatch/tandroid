// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ww1 extends e31 {
    public final /* synthetic */ vf2 d;
    public final /* synthetic */ ax1 e;

    public ww1(ax1 ax1Var, vf2 vf2Var) {
        this.e = ax1Var;
        this.d = vf2Var;
    }

    @Override // e31
    public final void c(boolean z) {
        if (z) {
            return;
        }
        an.i3(new ur1(this.e.a, (byte) 9), 250L);
    }

    @Override // e31
    public final void d() {
        qx1 qx1Var = this.e.a;
        vf2 vf2Var = this.d;
        qx1Var.Gc = vf2Var.getMessageObject().i1();
        qx1Var.Hc = 2;
        qx1Var.Ic = null;
        vf2Var.invalidate();
    }
}
