// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xv extends npf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ xv(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // npf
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
                i01 i01Var = oVar.M;
                if (i01Var != null) {
                    i01Var.F0 = z;
                    break;
                }
                break;
        }
    }

    @Override // npf
    public final void b() {
        switch (this.a) {
            case 0:
                if (cn.G3()) {
                    new d61(this.b.k0, null).i(xo6.M0(2131743640, null)).j();
                    break;
                }
                break;
        }
    }
}
