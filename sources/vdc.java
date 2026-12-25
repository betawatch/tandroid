// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum vdc extends hgc {
    public vdc() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(rdc rdcVar, mn1 mn1Var) {
        rdcVar.h("</".concat(rdcVar.h.toString()));
        mn1Var.q();
        rdcVar.c = hgc.c;
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.o()) {
            String e = mn1Var.e();
            rdcVar.i.y(e);
            rdcVar.h.append(e);
            return;
        }
        char d = mn1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (rdcVar.n()) {
                rdcVar.c = hgc.a0;
                return;
            } else {
                e(rdcVar, mn1Var);
                return;
            }
        }
        if (d == '/') {
            if (rdcVar.n()) {
                rdcVar.c = hgc.i0;
                return;
            } else {
                e(rdcVar, mn1Var);
                return;
            }
        }
        if (d != '>') {
            e(rdcVar, mn1Var);
        } else if (!rdcVar.n()) {
            e(rdcVar, mn1Var);
        } else {
            rdcVar.k();
            rdcVar.c = hgc.a;
        }
    }
}
