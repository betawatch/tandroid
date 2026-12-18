// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xu extends anf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ xu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // anf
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
                jz0 jz0Var = oVar.M;
                if (jz0Var != null) {
                    jz0Var.F0 = z;
                    break;
                }
                break;
        }
    }

    @Override // anf
    public final void b() {
        switch (this.a) {
            case 0:
                if (cm.F3()) {
                    new d51(this.b.k0, null).i(on6.M0(2131743714, null)).j();
                    break;
                }
                break;
        }
    }
}
