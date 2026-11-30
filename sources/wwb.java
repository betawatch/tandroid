// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum wwb extends izb {
    public wwb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(swb swbVar, kk1 kk1Var) {
        swbVar.h("</".concat(swbVar.h.toString()));
        kk1Var.q();
        swbVar.c = izb.c;
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            String e = kk1Var.e();
            swbVar.i.y(e);
            swbVar.h.append(e);
            return;
        }
        char d = kk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (swbVar.n()) {
                swbVar.c = izb.X;
                return;
            } else {
                e(swbVar, kk1Var);
                return;
            }
        }
        if (d == '/') {
            if (swbVar.n()) {
                swbVar.c = izb.f0;
                return;
            } else {
                e(swbVar, kk1Var);
                return;
            }
        }
        if (d != '>') {
            e(swbVar, kk1Var);
        } else if (!swbVar.n()) {
            e(swbVar, kk1Var);
        } else {
            swbVar.k();
            swbVar.c = izb.a;
        }
    }
}
