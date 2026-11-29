// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yu extends l3f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ yu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // l3f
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
                my0 my0Var = oVar.J;
                if (my0Var != null) {
                    my0Var.E0 = z;
                    break;
                }
                break;
        }
    }

    @Override // l3f
    public final void b() {
        switch (this.a) {
            case 0:
                if (hm.C3()) {
                    new d41(this.b.h0, null).i(nd6.M0(2131743815, null)).j();
                    break;
                }
                break;
        }
    }
}
