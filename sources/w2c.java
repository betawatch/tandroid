// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum w2c extends f4c {
    public w2c() {
        super("Rcdata", 2);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i == 0) {
            p1cVar.m(this);
            jl1Var.a();
            p1cVar.f((char) 65533);
        } else {
            if (i == '&') {
                p1cVar.a(f4c.d);
                return;
            }
            if (i == '<') {
                p1cVar.a(f4c.s);
            } else if (i != 65535) {
                p1cVar.h(jl1Var.g('&', '<', 0));
            } else {
                p1cVar.g(new h1c());
            }
        }
    }
}
