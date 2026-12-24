// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum wgc extends rhc {
    public wgc() {
        super("BeforeDoctypeName", 51);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        sec secVar = bfcVar.m;
        boolean o = on1Var.o();
        xgc xgcVar = rhc.t0;
        if (o) {
            secVar.s();
            bfcVar.c = xgcVar;
            return;
        }
        char d = on1Var.d();
        if (d == 0) {
            bfcVar.m(this);
            secVar.s();
            secVar.e.append((char) 65533);
            bfcVar.c = xgcVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                bfcVar.l(this);
                secVar.s();
                bfcVar.j();
                bfcVar.c = rhc.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            secVar.s();
            secVar.e.append(d);
            bfcVar.c = xgcVar;
        }
    }
}
