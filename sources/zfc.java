// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum zfc extends rhc {
    public zfc() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        wfc wfcVar = rhc.V;
        if (d == 0) {
            bfcVar.m(this);
            bfcVar.f((char) 65533);
            bfcVar.c = wfcVar;
            return;
        }
        if (d == '-') {
            bfcVar.f(d);
            return;
        }
        if (d == '<') {
            bfcVar.f(d);
            bfcVar.c = rhc.Y;
        } else if (d == '>') {
            bfcVar.f(d);
            bfcVar.c = rhc.f;
        } else if (d != 65535) {
            bfcVar.f(d);
            bfcVar.c = wfcVar;
        } else {
            bfcVar.l(this);
            bfcVar.c = rhc.a;
        }
    }
}
