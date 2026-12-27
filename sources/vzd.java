// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum vzd extends u0e {
    public vzd() {
        super("CommentEnd", 48);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        uxd uxdVar = eydVar.n;
        char d = in1Var.d();
        tzd tzdVar = u0e.n0;
        if (d == 0) {
            eydVar.m(this);
            StringBuilder sb = uxdVar.e;
            sb.append("--");
            sb.append((char) 65533);
            eydVar.c = tzdVar;
            return;
        }
        if (d == '!') {
            eydVar.m(this);
            eydVar.c = u0e.q0;
            return;
        }
        if (d == '-') {
            eydVar.m(this);
            uxdVar.e.append('-');
            return;
        }
        pyd pydVar = u0e.a;
        if (d == '>') {
            eydVar.i();
            eydVar.c = pydVar;
        } else if (d == 65535) {
            eydVar.l(this);
            eydVar.i();
            eydVar.c = pydVar;
        } else {
            eydVar.m(this);
            StringBuilder sb2 = uxdVar.e;
            sb2.append("--");
            sb2.append(d);
            eydVar.c = tzdVar;
        }
    }
}
