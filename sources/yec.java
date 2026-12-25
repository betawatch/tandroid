// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum yec extends hgc {
    public yec() {
        super("Rcdata", 2);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char i = mn1Var.i();
        if (i == 0) {
            rdcVar.m(this);
            mn1Var.a();
            rdcVar.f((char) 65533);
        } else {
            if (i == '&') {
                rdcVar.a(hgc.d);
                return;
            }
            if (i == '<') {
                rdcVar.a(hgc.s);
            } else if (i != 65535) {
                rdcVar.h(mn1Var.g('&', '<', 0));
            } else {
                rdcVar.g(new jdc());
            }
        }
    }
}
