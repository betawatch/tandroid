// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum y0c extends q2c {
    public y0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        v0c v0cVar = q2c.S;
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.f((char) 65533);
            a0cVar.c = v0cVar;
            return;
        }
        if (d == '-') {
            a0cVar.f(d);
            return;
        }
        if (d == '<') {
            a0cVar.f(d);
            a0cVar.c = q2c.V;
        } else if (d == '>') {
            a0cVar.f(d);
            a0cVar.c = q2c.f;
        } else if (d != 65535) {
            a0cVar.f(d);
            a0cVar.c = v0cVar;
        } else {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
        }
    }
}
