// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum wyb extends szb {
    public wyb() {
        super("Doctype", 50);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        xyb xybVar = szb.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            cxbVar.c = xybVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                cxbVar.m(this);
                cxbVar.c = xybVar;
                return;
            }
            cxbVar.l(this);
        }
        cxbVar.m(this);
        cxbVar.m.s();
        cxbVar.j();
        cxbVar.c = szb.a;
    }
}
