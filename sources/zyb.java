// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum zyb extends szb {
    public zyb() {
        super("AfterDoctypeName", 53);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        boolean j = il1Var.j();
        nxb nxbVar = szb.a;
        if (j) {
            cxbVar.l(this);
            cxbVar.j();
            cxbVar.c = nxbVar;
            return;
        }
        if (il1Var.n('\t', '\n', '\r', '\f', ' ')) {
            il1Var.a();
            return;
        }
        if (il1Var.m('>')) {
            cxbVar.j();
            cxbVar.a(nxbVar);
        } else if (il1Var.l("PUBLIC")) {
            cxbVar.c = szb.s0;
        } else if (il1Var.l("SYSTEM")) {
            cxbVar.c = szb.y0;
        } else {
            cxbVar.m(this);
            cxbVar.a(szb.D0);
        }
    }
}
