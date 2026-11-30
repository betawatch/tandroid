// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yt extends z2f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ yt(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // z2f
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
                nx0 nx0Var = oVar.J;
                if (nx0Var != null) {
                    nx0Var.E0 = z;
                    break;
                }
                break;
        }
    }

    @Override // z2f
    public final void b() {
        switch (this.a) {
            case 0:
                if (gl.D3()) {
                    new e31(this.b.h0, null).i(sc6.M0(2131743839, null)).j();
                    break;
                }
                break;
        }
    }
}
