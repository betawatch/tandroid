// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum xgc extends rhc {
    public xgc() {
        super("DoctypeName", 52);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        sec secVar = bfcVar.m;
        if (on1Var.o()) {
            secVar.e.append(on1Var.e());
            return;
        }
        char d = on1Var.d();
        if (d == 0) {
            bfcVar.m(this);
            secVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            mfc mfcVar = rhc.a;
            if (d == '>') {
                bfcVar.j();
                bfcVar.c = mfcVar;
                return;
            } else if (d == 65535) {
                bfcVar.l(this);
                bfcVar.j();
                bfcVar.c = mfcVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                secVar.e.append(d);
                return;
            }
        }
        bfcVar.c = rhc.u0;
    }
}
