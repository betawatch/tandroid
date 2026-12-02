// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yq1 extends nl0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ ov1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yq1(ov1 ov1Var, atb atbVar, int i, byte b) {
        super(i, atbVar);
        this.s = b;
        this.w = ov1Var;
    }

    @Override // nl0, ml0
    public final int K1() {
        int i;
        int i2;
        byte b = this.s;
        ov1 ov1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) ov1Var).currentAccount;
                if (!izd.d(i, ov1Var.Da)) {
                    return yn2.o(ov1Var.getThemedColor(etb.Je), or7.d4);
                }
                mv1 mv1Var = ov1Var.Da;
                if (mv1Var == null || mv1Var.b()) {
                    a();
                    return this.d;
                }
                a();
                return yn2.o(this.d, or7.s3);
            case 1:
                return ov1Var.x.K1();
            default:
                i2 = ((e) ov1Var).currentAccount;
                if (!izd.d(i2, ov1Var.Da)) {
                    return yn2.o(ov1Var.getThemedColor(etb.d6), or7.d4);
                }
                mv1 mv1Var2 = ov1Var.Da;
                if (mv1Var2 == null || mv1Var2.b()) {
                    a();
                    return this.d;
                }
                a();
                return yn2.o(this.d, or7.s3);
        }
    }

    @Override // nl0, ml0
    public final int V() {
        mv1 mv1Var;
        switch (this.s) {
            case 0:
                int V = super.V();
                if (V == 0 || (mv1Var = this.w.Da) == null || !mv1Var.b()) {
                    return V;
                }
                return 385875967;
            case 1:
                return 0;
            default:
                return super.V();
        }
    }

    @Override // nl0, ml0
    public final int u0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.u0();
        }
    }
}
