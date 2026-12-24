// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum y7c extends t9c {
    public y7c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i == 0) {
            d7cVar.m(this);
            rl1Var.a();
            d7cVar.f((char) 65533);
        } else if (i == '-') {
            d7cVar.f(i);
            d7cVar.a(t9c.T);
        } else if (i == '<') {
            d7cVar.f(i);
            d7cVar.a(t9c.V);
        } else if (i != 65535) {
            d7cVar.h(rl1Var.g('-', '<', 0));
        } else {
            d7cVar.l(this);
            d7cVar.c = t9c.a;
        }
    }
}
