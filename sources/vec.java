// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum vec extends hgc {
    public vec() {
        super("BeforeAttributeValue", 36);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        zec zecVar = hgc.g0;
        if (d == 0) {
            rdcVar.m(this);
            rdcVar.i.v((char) 65533);
            rdcVar.c = zecVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                rdcVar.c = hgc.e0;
                return;
            }
            if (d != '`') {
                cec cecVar = hgc.a;
                if (d == 65535) {
                    rdcVar.l(this);
                    rdcVar.k();
                    rdcVar.c = cecVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    mn1Var.q();
                    rdcVar.c = zecVar;
                    return;
                }
                if (d == '\'') {
                    rdcVar.c = hgc.f0;
                    return;
                }
                switch (d) {
                    case v28.w0 /* 60 */:
                    case v28.x0 /* 61 */:
                        break;
                    case v28.y0 /* 62 */:
                        rdcVar.m(this);
                        rdcVar.k();
                        rdcVar.c = cecVar;
                        break;
                    default:
                        mn1Var.q();
                        rdcVar.c = zecVar;
                        break;
                }
                return;
            }
            rdcVar.m(this);
            rdcVar.i.v(d);
            rdcVar.c = zecVar;
        }
    }
}
