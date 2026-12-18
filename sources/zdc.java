// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum zdc extends lfc {
    public zdc() {
        super("BeforeAttributeValue", 36);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        dec decVar = lfc.g0;
        if (d == 0) {
            vccVar.m(this);
            vccVar.i.v((char) 65533);
            vccVar.c = decVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                vccVar.c = lfc.e0;
                return;
            }
            if (d != '`') {
                gdc gdcVar = lfc.a;
                if (d == 65535) {
                    vccVar.l(this);
                    vccVar.k();
                    vccVar.c = gdcVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    qm1Var.q();
                    vccVar.c = decVar;
                    return;
                }
                if (d == '\'') {
                    vccVar.c = lfc.f0;
                    return;
                }
                switch (d) {
                    case v18.w0 /* 60 */:
                    case v18.x0 /* 61 */:
                        break;
                    case v18.y0 /* 62 */:
                        vccVar.m(this);
                        vccVar.k();
                        vccVar.c = gdcVar;
                        break;
                    default:
                        qm1Var.q();
                        vccVar.c = decVar;
                        break;
                }
                return;
            }
            vccVar.m(this);
            vccVar.i.v(d);
            vccVar.c = decVar;
        }
    }
}
