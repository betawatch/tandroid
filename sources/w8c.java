// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum w8c extends t9c {
    public w8c() {
        super("CommentEndBang", 49);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        t6c t6cVar = d7cVar.n;
        char d = rl1Var.d();
        s8c s8cVar = t9c.k0;
        if (d == 0) {
            d7cVar.m(this);
            StringBuilder sb = t6cVar.e;
            sb.append("--!");
            sb.append((char) 65533);
            d7cVar.c = s8cVar;
            return;
        }
        if (d == '-') {
            t6cVar.e.append("--!");
            d7cVar.c = t9c.l0;
            return;
        }
        o7c o7cVar = t9c.a;
        if (d == '>') {
            d7cVar.i();
            d7cVar.c = o7cVar;
        } else if (d == 65535) {
            d7cVar.l(this);
            d7cVar.i();
            d7cVar.c = o7cVar;
        } else {
            StringBuilder sb2 = t6cVar.e;
            sb2.append("--!");
            sb2.append(d);
            d7cVar.c = s8cVar;
        }
    }
}
