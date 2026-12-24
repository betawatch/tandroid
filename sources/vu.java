// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vu extends tef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ vu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // tef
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
                ry0 ry0Var = oVar.J;
                if (ry0Var != null) {
                    ry0Var.C0 = z;
                    break;
                }
                break;
        }
    }

    @Override // tef
    public final void b() {
        switch (this.a) {
            case 0:
                if (bm.G3()) {
                    new j41(this.b.h0, null).i(wi6.M0(2131743671, null)).j();
                    break;
                }
                break;
        }
    }
}
