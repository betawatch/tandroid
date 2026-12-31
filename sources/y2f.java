// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum y2f extends s3f {
    public y2f() {
        super("DoctypeName", 52);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        t0f t0fVar = c1fVar.m;
        if (fl1Var.o()) {
            t0fVar.e.append(fl1Var.e());
            return;
        }
        char d = fl1Var.d();
        if (d == 0) {
            c1fVar.m(this);
            t0fVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            n1f n1fVar = s3f.a;
            if (d == '>') {
                c1fVar.j();
                c1fVar.c = n1fVar;
                return;
            } else if (d == 65535) {
                c1fVar.l(this);
                c1fVar.j();
                c1fVar.c = n1fVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                t0fVar.e.append(d);
                return;
            }
        }
        c1fVar.c = s3f.u0;
    }
}
