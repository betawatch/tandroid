// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum xpe extends vre {
    public xpe() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (!xl1Var.o()) {
            fpeVar.h("</");
            fpeVar.c = vre.O;
            return;
        }
        fpeVar.d(false);
        ape apeVar = fpeVar.i;
        char i = xl1Var.i();
        apeVar.getClass();
        apeVar.y(String.valueOf(i));
        fpeVar.h.append(xl1Var.i());
        fpeVar.a(vre.T);
    }
}
