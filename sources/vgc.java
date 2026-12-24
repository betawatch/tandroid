// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum vgc extends rhc {
    public vgc() {
        super("Doctype", 50);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        wgc wgcVar = rhc.s0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            bfcVar.c = wgcVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                bfcVar.m(this);
                bfcVar.c = wgcVar;
                return;
            }
            bfcVar.l(this);
        }
        bfcVar.m(this);
        bfcVar.m.s();
        bfcVar.j();
        bfcVar.c = rhc.a;
    }
}
