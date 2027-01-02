// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum x2f extends w3f {
    public x2f() {
        super("CommentEnd", 48);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        w0f w0fVar = g1fVar.n;
        char d = yk1Var.d();
        v2f v2fVar = w3f.n0;
        if (d == 0) {
            g1fVar.m(this);
            StringBuilder sb = w0fVar.e;
            sb.append("--");
            sb.append((char) 65533);
            g1fVar.c = v2fVar;
            return;
        }
        if (d == '!') {
            g1fVar.m(this);
            g1fVar.c = w3f.q0;
            return;
        }
        if (d == '-') {
            g1fVar.m(this);
            w0fVar.e.append('-');
            return;
        }
        r1f r1fVar = w3f.a;
        if (d == '>') {
            g1fVar.i();
            g1fVar.c = r1fVar;
        } else if (d == 65535) {
            g1fVar.l(this);
            g1fVar.i();
            g1fVar.c = r1fVar;
        } else {
            g1fVar.m(this);
            StringBuilder sb2 = w0fVar.e;
            sb2.append("--");
            sb2.append(d);
            g1fVar.c = v2fVar;
        }
    }
}
