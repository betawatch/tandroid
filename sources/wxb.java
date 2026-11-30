// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum wxb extends izb {
    public wxb() {
        super("BeforeAttributeValue", 36);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        ayb aybVar = izb.d0;
        if (d == 0) {
            swbVar.m(this);
            swbVar.i.v((char) 65533);
            swbVar.c = aybVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                swbVar.c = izb.b0;
                return;
            }
            if (d != '`') {
                dxb dxbVar = izb.a;
                if (d == 65535) {
                    swbVar.l(this);
                    swbVar.k();
                    swbVar.c = dxbVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    kk1Var.q();
                    swbVar.c = aybVar;
                    return;
                }
                if (d == '\'') {
                    swbVar.c = izb.c0;
                    return;
                }
                switch (d) {
                    case ep7.w0 /* 60 */:
                    case ep7.x0 /* 61 */:
                        break;
                    case ep7.y0 /* 62 */:
                        swbVar.m(this);
                        swbVar.k();
                        swbVar.c = dxbVar;
                        break;
                    default:
                        kk1Var.q();
                        swbVar.c = aybVar;
                        break;
                }
                return;
            }
            swbVar.m(this);
            swbVar.i.v(d);
            swbVar.c = aybVar;
        }
    }
}
