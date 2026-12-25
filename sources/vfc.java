// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum vfc extends hgc {
    public vfc() {
        super("BetweenDoctypePublicAndSystemIdentifiers", 59);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            return;
        }
        if (d == '\"') {
            rdcVar.m(this);
            rdcVar.c = hgc.D0;
            return;
        }
        if (d == '\'') {
            rdcVar.m(this);
            rdcVar.c = hgc.E0;
            return;
        }
        cec cecVar = hgc.a;
        if (d == '>') {
            rdcVar.j();
            rdcVar.c = cecVar;
        } else if (d != 65535) {
            rdcVar.m(this);
            rdcVar.c = hgc.G0;
        } else {
            rdcVar.l(this);
            rdcVar.j();
            rdcVar.c = cecVar;
        }
    }
}
