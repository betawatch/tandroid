// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum w0c extends v1c {
    public w0c() {
        super("CommentEnd", 48);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        vyb vybVar = fzbVar.n;
        char d = wk1Var.d();
        u0c u0cVar = v1c.k0;
        if (d == 0) {
            fzbVar.m(this);
            StringBuilder sb = vybVar.e;
            sb.append("--");
            sb.append((char) 65533);
            fzbVar.c = u0cVar;
            return;
        }
        if (d == '!') {
            fzbVar.m(this);
            fzbVar.c = v1c.n0;
            return;
        }
        if (d == '-') {
            fzbVar.m(this);
            vybVar.e.append('-');
            return;
        }
        qzb qzbVar = v1c.a;
        if (d == '>') {
            fzbVar.i();
            fzbVar.c = qzbVar;
        } else if (d == 65535) {
            fzbVar.l(this);
            fzbVar.i();
            fzbVar.c = qzbVar;
        } else {
            fzbVar.m(this);
            StringBuilder sb2 = vybVar.e;
            sb2.append("--");
            sb2.append(d);
            fzbVar.c = u0cVar;
        }
    }
}
