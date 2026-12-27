// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vv extends r7h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ vv(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // r7h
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
                d01 d01Var = oVar.M;
                if (d01Var != null) {
                    d01Var.F0 = z;
                    break;
                }
                break;
        }
    }

    @Override // r7h
    public final void b() {
        switch (this.a) {
            case 0:
                if (an.H3()) {
                    new w51(this.b.k0, null).i(oo6.M0(2131743643, null)).j();
                    break;
                }
                break;
        }
    }
}
