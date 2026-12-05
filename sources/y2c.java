// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum y2c extends f4c {
    public y2c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        q2c q2cVar = f4c.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            p1cVar.c = q2cVar;
            return;
        }
        if (d == '/') {
            p1cVar.c = f4c.f0;
            return;
        }
        a2c a2cVar = f4c.a;
        if (d == '>') {
            p1cVar.k();
            p1cVar.c = a2cVar;
        } else if (d == 65535) {
            p1cVar.l(this);
            p1cVar.c = a2cVar;
        } else {
            p1cVar.m(this);
            jl1Var.q();
            p1cVar.c = q2cVar;
        }
    }
}
