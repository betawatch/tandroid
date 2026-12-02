// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
                    new p31(this.b.h0, null).i(ue6.M0(2131743834, null)).j();
                    break;
                }
                break;
        }
    }
}
