// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum xec extends hgc {
    public xec() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        String g = mn1Var.g(hgc.I0);
        int length = g.length();
        mdc mdcVar = rdcVar.i;
        if (length > 0) {
            mdcVar.w(g);
        } else {
            mdcVar.j = true;
        }
        char d = mn1Var.d();
        if (d == 0) {
            rdcVar.m(this);
            rdcVar.i.v((char) 65533);
            return;
        }
        if (d == 65535) {
            rdcVar.l(this);
            rdcVar.c = hgc.a;
            return;
        }
        if (d != '&') {
            if (d != '\'') {
                rdcVar.i.v(d);
                return;
            } else {
                rdcVar.c = hgc.h0;
                return;
            }
        }
        int[] c = rdcVar.c('\'', true);
        mdc mdcVar2 = rdcVar.i;
        if (c != null) {
            mdcVar2.x(c);
        } else {
            mdcVar2.v('&');
        }
    }
}
