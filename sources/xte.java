// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum xte extends wue {
    public xte() {
        super("CommentEnd", 48);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        wre wreVar = gseVar.n;
        char d = yl1Var.d();
        vte vteVar = wue.n0;
        if (d == 0) {
            gseVar.m(this);
            StringBuilder sb = wreVar.e;
            sb.append("--");
            sb.append((char) 65533);
            gseVar.c = vteVar;
            return;
        }
        if (d == '!') {
            gseVar.m(this);
            gseVar.c = wue.q0;
            return;
        }
        if (d == '-') {
            gseVar.m(this);
            wreVar.e.append('-');
            return;
        }
        rse rseVar = wue.a;
        if (d == '>') {
            gseVar.i();
            gseVar.c = rseVar;
        } else if (d == 65535) {
            gseVar.l(this);
            gseVar.i();
            gseVar.c = rseVar;
        } else {
            gseVar.m(this);
            StringBuilder sb2 = wreVar.e;
            sb2.append("--");
            sb2.append(d);
            gseVar.c = vteVar;
        }
    }
}
