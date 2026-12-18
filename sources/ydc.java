// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum ydc extends lfc {
    public ydc() {
        super("AfterAttributeName", 35);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        xdc xdcVar = lfc.b0;
        if (d == 0) {
            vccVar.m(this);
            vccVar.i.u((char) 65533);
            vccVar.c = xdcVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    vccVar.c = lfc.i0;
                    return;
                }
                gdc gdcVar = lfc.a;
                if (d == 65535) {
                    vccVar.l(this);
                    vccVar.c = gdcVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case v18.w0 /* 60 */:
                        break;
                    case v18.x0 /* 61 */:
                        vccVar.c = lfc.d0;
                        break;
                    case v18.y0 /* 62 */:
                        vccVar.k();
                        vccVar.c = gdcVar;
                        break;
                    default:
                        vccVar.i.A();
                        qm1Var.q();
                        vccVar.c = xdcVar;
                        break;
                }
                return;
            }
            vccVar.m(this);
            vccVar.i.A();
            vccVar.i.u(d);
            vccVar.c = xdcVar;
        }
    }
}
