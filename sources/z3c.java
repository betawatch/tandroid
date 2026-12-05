// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum z3c extends f4c {
    public z3c() {
        super("BogusDoctype", 65);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        a2c a2cVar = f4c.a;
        if (d == '>') {
            p1cVar.j();
            p1cVar.c = a2cVar;
        } else {
            if (d != 65535) {
                return;
            }
            p1cVar.j();
            p1cVar.c = a2cVar;
        }
    }
}
