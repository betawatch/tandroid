// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum vxd extends izd {
    public vxd() {
        super("AfterAttributeName", 35);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        uxd uxdVar = izd.b0;
        if (d == 0) {
            swdVar.m(this);
            swdVar.i.u((char) 65533);
            swdVar.c = uxdVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    swdVar.c = izd.i0;
                    return;
                }
                dxd dxdVar = izd.a;
                if (d == 65535) {
                    swdVar.l(this);
                    swdVar.c = dxdVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case q28.w0 /* 60 */:
                        break;
                    case q28.x0 /* 61 */:
                        swdVar.c = izd.d0;
                        break;
                    case q28.y0 /* 62 */:
                        swdVar.k();
                        swdVar.c = dxdVar;
                        break;
                    default:
                        swdVar.i.A();
                        hn1Var.q();
                        swdVar.c = uxdVar;
                        break;
                }
                return;
            }
            swdVar.m(this);
            swdVar.i.A();
            swdVar.i.u(d);
            swdVar.c = uxdVar;
        }
    }
}
