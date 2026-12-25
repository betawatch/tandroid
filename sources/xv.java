// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xv extends hof {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ xv(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // hof
    public final void a(boolean z) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (z) {
                    oVar.l0.h(false);
                    break;
                }
                break;
            default:
                h01 h01Var = oVar.M;
                if (h01Var != null) {
                    h01Var.F0 = z;
                    break;
                }
                break;
        }
    }

    @Override // hof
    public final void b() {
        switch (this.a) {
            case 0:
                if (cn.G3()) {
                    new b61(this.b.k0, null).i(uo6.M0(2131743643, null)).j();
                    break;
                }
                break;
        }
    }
}
