// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vv extends f9h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ vv(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // f9h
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

    @Override // f9h
    public final void b() {
        switch (this.a) {
            case 0:
                if (an.H3()) {
                    new x51(this.b.k0, null).i(qo6.M0(2131743643, null)).j();
                    break;
                }
                break;
        }
    }
}
