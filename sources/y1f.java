// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum y1f extends w3f {
    public y1f() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        if (!yk1Var.o()) {
            g1fVar.h("</");
            g1fVar.c = w3f.O;
            return;
        }
        g1fVar.d(false);
        b1f b1fVar = g1fVar.i;
        char i = yk1Var.i();
        b1fVar.getClass();
        b1fVar.y(String.valueOf(i));
        g1fVar.h.append(yk1Var.i());
        g1fVar.a(w3f.T);
    }
}
