// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum wwd extends izd {
    public wwd() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(swd swdVar, hn1 hn1Var) {
        swdVar.h("</".concat(swdVar.h.toString()));
        hn1Var.q();
        swdVar.c = izd.c;
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        if (hn1Var.o()) {
            String e = hn1Var.e();
            swdVar.i.y(e);
            swdVar.h.append(e);
            return;
        }
        char d = hn1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (swdVar.n()) {
                swdVar.c = izd.a0;
                return;
            } else {
                e(swdVar, hn1Var);
                return;
            }
        }
        if (d == '/') {
            if (swdVar.n()) {
                swdVar.c = izd.i0;
                return;
            } else {
                e(swdVar, hn1Var);
                return;
            }
        }
        if (d != '>') {
            e(swdVar, hn1Var);
        } else if (!swdVar.n()) {
            e(swdVar, hn1Var);
        } else {
            swdVar.k();
            swdVar.c = izd.a;
        }
    }
}
