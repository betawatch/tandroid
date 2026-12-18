// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum zcc extends lfc {
    public zcc() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(vcc vccVar, qm1 qm1Var) {
        vccVar.h("</".concat(vccVar.h.toString()));
        qm1Var.q();
        vccVar.c = lfc.c;
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.o()) {
            String e = qm1Var.e();
            vccVar.i.y(e);
            vccVar.h.append(e);
            return;
        }
        char d = qm1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (vccVar.n()) {
                vccVar.c = lfc.a0;
                return;
            } else {
                e(vccVar, qm1Var);
                return;
            }
        }
        if (d == '/') {
            if (vccVar.n()) {
                vccVar.c = lfc.i0;
                return;
            } else {
                e(vccVar, qm1Var);
                return;
            }
        }
        if (d != '>') {
            e(vccVar, qm1Var);
        } else if (!vccVar.n()) {
            e(vccVar, qm1Var);
        } else {
            vccVar.k();
            vccVar.c = lfc.a;
        }
    }
}
