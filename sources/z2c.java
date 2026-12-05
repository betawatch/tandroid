// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum z2c extends f4c {
    public z2c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        a2c a2cVar = f4c.a;
        if (d == '>') {
            p1cVar.i.l = true;
            p1cVar.k();
            p1cVar.c = a2cVar;
        } else if (d == 65535) {
            p1cVar.l(this);
            p1cVar.c = a2cVar;
        } else {
            p1cVar.m(this);
            jl1Var.q();
            p1cVar.c = f4c.X;
        }
    }
}
