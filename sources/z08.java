// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z08 implements ru3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b28 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ z08(b28 b28Var, boolean z, byte b) {
        this.a = b;
        this.b = b28Var;
        this.c = z;
    }

    @Override // ru3
    public final void a(mva mvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                l18 l18Var = b28Var.q1;
                if (mvaVar == b28Var.w1) {
                    b28Var.w1 = null;
                    if (!z2) {
                        l18Var.setVisibility(8);
                        zb8.e(b28Var.z1).g();
                        l18Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                v08 v08Var = b28Var.g1;
                if (mvaVar == b28Var.p1) {
                    b28Var.p1 = null;
                    if (!z2) {
                        v08Var.setVisibility(8);
                    }
                    v08Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
