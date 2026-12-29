// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb1 implements gw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc1 b;

    public /* synthetic */ wb1(cc1 cc1Var, byte b) {
        this.a = b;
        this.b = cc1Var;
    }

    @Override // gw3
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        cc1 cc1Var = this.b;
        switch (b) {
            case 0:
                cc1Var.g0 = cc1Var.S ? f / 500.0f : 1.0f - (f / 500.0f);
                cc1Var.fragmentView.invalidate();
                break;
            default:
                cc1Var.J = f / 500.0f;
                cc1Var.fragmentView.invalidate();
                break;
        }
    }
}
