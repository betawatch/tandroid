// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb1 implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bc1 b;

    public /* synthetic */ vb1(bc1 bc1Var, byte b) {
        this.a = b;
        this.b = bc1Var;
    }

    @Override // fw3
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        bc1 bc1Var = this.b;
        switch (b) {
            case 0:
                bc1Var.g0 = bc1Var.S ? f / 500.0f : 1.0f - (f / 500.0f);
                bc1Var.fragmentView.invalidate();
                break;
            default:
                bc1Var.J = f / 500.0f;
                bc1Var.fragmentView.invalidate();
                break;
        }
    }
}
