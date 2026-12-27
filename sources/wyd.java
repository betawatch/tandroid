// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum wyd extends u0e {
    public wyd() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        if (!in1Var.o()) {
            eydVar.h("</");
            eydVar.c = u0e.O;
            return;
        }
        eydVar.d(false);
        zxd zxdVar = eydVar.i;
        char i = in1Var.i();
        zxdVar.getClass();
        zxdVar.y(String.valueOf(i));
        eydVar.h.append(in1Var.i());
        eydVar.a(u0e.T);
    }
}
