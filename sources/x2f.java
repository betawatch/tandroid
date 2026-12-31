// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum x2f extends s3f {
    public x2f() {
        super("BeforeDoctypeName", 51);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        t0f t0fVar = c1fVar.m;
        boolean o = fl1Var.o();
        y2f y2fVar = s3f.t0;
        if (o) {
            t0fVar.s();
            c1fVar.c = y2fVar;
            return;
        }
        char d = fl1Var.d();
        if (d == 0) {
            c1fVar.m(this);
            t0fVar.s();
            t0fVar.e.append((char) 65533);
            c1fVar.c = y2fVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                c1fVar.l(this);
                t0fVar.s();
                c1fVar.j();
                c1fVar.c = s3f.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            t0fVar.s();
            t0fVar.e.append(d);
            c1fVar.c = y2fVar;
        }
    }
}
