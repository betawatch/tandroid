// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xt extends v5f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ xt(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // v5f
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
                yx0 yx0Var = oVar.J;
                if (yx0Var != null) {
                    yx0Var.C0 = z;
                    break;
                }
                break;
        }
    }

    @Override // v5f
    public final void b() {
        switch (this.a) {
            case 0:
                if (gl.D3()) {
                    new p31(this.b.h0, null).i(ve6.M0(2131743839, null)).j();
                    break;
                }
                break;
        }
    }
}
