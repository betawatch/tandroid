// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum yse extends wue {
    public yse() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        if (!yl1Var.o()) {
            gseVar.h("</");
            gseVar.c = wue.O;
            return;
        }
        gseVar.d(false);
        bse bseVar = gseVar.i;
        char i = yl1Var.i();
        bseVar.getClass();
        bseVar.y(String.valueOf(i));
        gseVar.h.append(yl1Var.i());
        gseVar.a(wue.T);
    }
}
