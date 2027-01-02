// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum x1f extends w3f {
    public x1f() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        if (yk1Var.o()) {
            g1fVar.e();
            g1fVar.h.append(yk1Var.i());
            g1fVar.h("<" + yk1Var.i());
            g1fVar.a(w3f.U);
            return;
        }
        if (yk1Var.m('/')) {
            g1fVar.e();
            g1fVar.a(w3f.S);
        } else {
            g1fVar.f('<');
            g1fVar.c = w3f.O;
        }
    }
}
