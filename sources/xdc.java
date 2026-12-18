// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum xdc extends lfc {
    public xdc() {
        super("AttributeName", 34);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        String h = qm1Var.h(lfc.K0);
        qcc qccVar = vccVar.i;
        String str = qccVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        qccVar.g = h;
        char d = qm1Var.d();
        if (d == 0) {
            vccVar.m(this);
            vccVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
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
                            vccVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            vccVar.m(this);
            vccVar.i.u(d);
            return;
        }
        vccVar.c = lfc.c0;
    }
}
