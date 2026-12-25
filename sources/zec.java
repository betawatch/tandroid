// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum zec extends hgc {
    public zec() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        String h = mn1Var.h(hgc.L0);
        if (h.length() > 0) {
            rdcVar.i.w(h);
        }
        char d = mn1Var.d();
        if (d == 0) {
            rdcVar.m(this);
            rdcVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                cec cecVar = hgc.a;
                if (d == 65535) {
                    rdcVar.l(this);
                    rdcVar.c = cecVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = rdcVar.c('>', true);
                        mdc mdcVar = rdcVar.i;
                        if (c != null) {
                            mdcVar.x(c);
                            return;
                        } else {
                            mdcVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case v28.w0 /* 60 */:
                            case v28.x0 /* 61 */:
                                break;
                            case v28.y0 /* 62 */:
                                rdcVar.k();
                                rdcVar.c = cecVar;
                                break;
                            default:
                                rdcVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            rdcVar.m(this);
            rdcVar.i.v(d);
            return;
        }
        rdcVar.c = hgc.a0;
    }
}
