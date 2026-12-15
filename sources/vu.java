// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vu extends nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ vu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // nbf
    public final void a(boolean z) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (z) {
                    oVar.i0.h(false);
                    break;
                }
                break;
            default:
                vy0 vy0Var = oVar.J;
                if (vy0Var != null) {
                    vy0Var.C0 = z;
                    break;
                }
                break;
        }
    }

    @Override // nbf
    public final void b() {
        switch (this.a) {
            case 0:
                if (bm.F3()) {
                    new m41(this.b.h0, null).i(ii6.M0(2131743750, null)).j();
                    break;
                }
                break;
        }
    }
}
