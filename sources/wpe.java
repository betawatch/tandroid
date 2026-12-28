// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum wpe extends vre {
    public wpe() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.o()) {
            fpeVar.e();
            fpeVar.h.append(xl1Var.i());
            fpeVar.h("<" + xl1Var.i());
            fpeVar.a(vre.U);
            return;
        }
        if (xl1Var.m('/')) {
            fpeVar.e();
            fpeVar.a(vre.S);
        } else {
            fpeVar.f('<');
            fpeVar.c = vre.O;
        }
    }
}
