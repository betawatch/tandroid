// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum vyd extends u0e {
    public vyd() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.o()) {
            eydVar.e();
            eydVar.h.append(in1Var.i());
            eydVar.h("<" + in1Var.i());
            eydVar.a(u0e.U);
            return;
        }
        if (in1Var.m('/')) {
            eydVar.e();
            eydVar.a(u0e.S);
        } else {
            eydVar.f('<');
            eydVar.c = u0e.O;
        }
    }
}
