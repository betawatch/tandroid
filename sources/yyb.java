// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum yyb extends szb {
    public yyb() {
        super("DoctypeName", 52);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        twb twbVar = cxbVar.m;
        if (il1Var.o()) {
            twbVar.e.append(il1Var.e());
            return;
        }
        char d = il1Var.d();
        if (d == 0) {
            cxbVar.m(this);
            twbVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            nxb nxbVar = szb.a;
            if (d == '>') {
                cxbVar.j();
                cxbVar.c = nxbVar;
                return;
            } else if (d == 65535) {
                cxbVar.l(this);
                cxbVar.j();
                cxbVar.c = nxbVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                twbVar.e.append(d);
                return;
            }
        }
        cxbVar.c = szb.r0;
    }
}
