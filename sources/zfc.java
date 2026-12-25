// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum zfc extends hgc {
    public zfc() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        idc idcVar = rdcVar.m;
        char d = mn1Var.d();
        if (d == 0) {
            rdcVar.m(this);
            idcVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            rdcVar.c = hgc.F0;
            return;
        }
        cec cecVar = hgc.a;
        if (d == '>') {
            rdcVar.m(this);
            rdcVar.j();
            rdcVar.c = cecVar;
        } else {
            if (d != 65535) {
                idcVar.g.append(d);
                return;
            }
            rdcVar.l(this);
            rdcVar.j();
            rdcVar.c = cecVar;
        }
    }
}
