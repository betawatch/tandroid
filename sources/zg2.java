// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg2 implements rm6, xra {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah2 b;

    public /* synthetic */ zg2(ah2 ah2Var, byte b) {
        this.a = b;
        this.b = ah2Var;
    }

    @Override // rm6
    public final boolean a(sm6 sm6Var, boolean z) {
        eh2 eh2Var = this.b.d;
        return eh2Var.h0(eh2Var.a.E(((Integer) sm6Var.getTag()).intValue()), !z, sm6Var);
    }

    @Override // xra
    public final void j(int i) {
        byte b = this.a;
        boolean z = true;
        ah2 ah2Var = this.b;
        switch (b) {
            case 1:
                eh2 eh2Var = ah2Var.d;
                if (eh2Var.r != null) {
                    int i2 = eh2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    eh2Var.p1 = i;
                    if (z) {
                        yg2 z0 = eh2Var.z0();
                        eh2Var.E0();
                        eh2Var.C0(z0);
                    }
                    eh2Var.a.g(eh2Var.P0);
                    break;
                }
                break;
            default:
                ah2Var.d.s1 = i + 1;
                break;
        }
    }

    @Override // xra
    public final void m() {
        byte b = this.a;
    }

    private final void b() {
    }

    private final void c() {
    }
}
