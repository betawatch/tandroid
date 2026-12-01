// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xt extends w5f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ xt(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // w5f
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

    @Override // w5f
    public final void b() {
        switch (this.a) {
            case 0:
                if (gl.D3()) {
                    new p31(this.b.h0, null).i(ue6.M0(2131743837, null)).j();
                    break;
                }
                break;
        }
    }
}
