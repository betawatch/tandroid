// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vu extends pbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ vu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // pbf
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

    @Override // pbf
    public final void b() {
        switch (this.a) {
            case 0:
                if (bm.F3()) {
                    new m41(this.b.h0, null).i(ki6.M0(2131743750, null)).j();
                    break;
                }
                break;
        }
    }
}
