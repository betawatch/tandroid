// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vu extends bbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ vu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // bbf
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

    @Override // bbf
    public final void b() {
        switch (this.a) {
            case 0:
                if (bm.F3()) {
                    new m41(this.b.h0, null).i(fi6.M0(2131743750, null)).j();
                    break;
                }
                break;
        }
    }
}
