// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum ygc extends rhc {
    public ygc() {
        super("AfterDoctypeName", 53);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        boolean j = on1Var.j();
        mfc mfcVar = rhc.a;
        if (j) {
            bfcVar.l(this);
            bfcVar.j();
            bfcVar.c = mfcVar;
            return;
        }
        if (on1Var.n('\t', '\n', '\r', '\f', ' ')) {
            on1Var.a();
            return;
        }
        if (on1Var.m('>')) {
            bfcVar.j();
            bfcVar.a(mfcVar);
        } else if (on1Var.l("PUBLIC")) {
            bfcVar.c = rhc.v0;
        } else if (on1Var.l("SYSTEM")) {
            bfcVar.c = rhc.B0;
        } else {
            bfcVar.m(this);
            bfcVar.a(rhc.G0);
        }
    }
}
