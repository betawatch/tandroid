// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum zgc extends rhc {
    public zgc() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            bfcVar.c = rhc.w0;
            return;
        }
        if (d == '\"') {
            bfcVar.m(this);
            bfcVar.c = rhc.x0;
            return;
        }
        if (d == '\'') {
            bfcVar.m(this);
            bfcVar.c = rhc.y0;
            return;
        }
        mfc mfcVar = rhc.a;
        if (d == '>') {
            bfcVar.m(this);
            bfcVar.j();
            bfcVar.c = mfcVar;
        } else if (d != 65535) {
            bfcVar.m(this);
            bfcVar.c = rhc.G0;
        } else {
            bfcVar.l(this);
            bfcVar.j();
            bfcVar.c = mfcVar;
        }
    }
}
