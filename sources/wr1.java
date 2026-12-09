// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wr1 extends jm0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ kw1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wr1(kw1 kw1Var, iwb iwbVar, int i, byte b) {
        super(i, iwbVar);
        this.s = b;
        this.w = kw1Var;
    }

    @Override // jm0, im0
    public final int C0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.C0();
        }
    }

    @Override // jm0, im0
    public final int U() {
        iw1 iw1Var;
        switch (this.s) {
            case 0:
                int U = super.U();
                if (U == 0 || (iw1Var = this.w.Da) == null || !iw1Var.b()) {
                    return U;
                }
                return 385875967;
            case 1:
                return 0;
            default:
                return super.U();
        }
    }

    @Override // jm0, im0
    public final int Z1() {
        int i;
        int i2;
        byte b = this.s;
        kw1 kw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) kw1Var).currentAccount;
                if (!v2e.d(i, kw1Var.Da)) {
                    return vo2.o(kw1Var.getThemedColor(nwb.Je), dv7.d4);
                }
                iw1 iw1Var = kw1Var.Da;
                if (iw1Var == null || iw1Var.b()) {
                    a();
                    return this.d;
                }
                a();
                return vo2.o(this.d, dv7.s3);
            case 1:
                return kw1Var.x.Z1();
            default:
                i2 = ((e) kw1Var).currentAccount;
                if (!v2e.d(i2, kw1Var.Da)) {
                    return vo2.o(kw1Var.getThemedColor(nwb.d6), dv7.d4);
                }
                iw1 iw1Var2 = kw1Var.Da;
                if (iw1Var2 == null || iw1Var2.b()) {
                    a();
                    return this.d;
                }
                a();
                return vo2.o(this.d, dv7.s3);
        }
    }
}
