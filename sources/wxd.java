// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum wxd extends izd {
    public wxd() {
        super("BeforeAttributeValue", 36);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        ayd aydVar = izd.g0;
        if (d == 0) {
            swdVar.m(this);
            swdVar.i.v((char) 65533);
            swdVar.c = aydVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                swdVar.c = izd.e0;
                return;
            }
            if (d != '`') {
                dxd dxdVar = izd.a;
                if (d == 65535) {
                    swdVar.l(this);
                    swdVar.k();
                    swdVar.c = dxdVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    hn1Var.q();
                    swdVar.c = aydVar;
                    return;
                }
                if (d == '\'') {
                    swdVar.c = izd.f0;
                    return;
                }
                switch (d) {
                    case q28.w0 /* 60 */:
                    case q28.x0 /* 61 */:
                        break;
                    case q28.y0 /* 62 */:
                        swdVar.m(this);
                        swdVar.k();
                        swdVar.c = dxdVar;
                        break;
                    default:
                        hn1Var.q();
                        swdVar.c = aydVar;
                        break;
                }
                return;
            }
            swdVar.m(this);
            swdVar.i.v(d);
            swdVar.c = aydVar;
        }
    }
}
