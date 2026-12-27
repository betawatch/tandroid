// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum wyd extends izd {
    public wyd() {
        super("BetweenDoctypePublicAndSystemIdentifiers", 59);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            return;
        }
        if (d == '\"') {
            swdVar.m(this);
            swdVar.c = izd.D0;
            return;
        }
        if (d == '\'') {
            swdVar.m(this);
            swdVar.c = izd.E0;
            return;
        }
        dxd dxdVar = izd.a;
        if (d == '>') {
            swdVar.j();
            swdVar.c = dxdVar;
        } else if (d != 65535) {
            swdVar.m(this);
            swdVar.c = izd.G0;
        } else {
            swdVar.l(this);
            swdVar.j();
            swdVar.c = dxdVar;
        }
    }
}
