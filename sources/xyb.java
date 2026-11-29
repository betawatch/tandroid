// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum xyb extends szb {
    public xyb() {
        super("BeforeDoctypeName", 51);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        twb twbVar = cxbVar.m;
        boolean o = il1Var.o();
        yyb yybVar = szb.q0;
        if (o) {
            twbVar.s();
            cxbVar.c = yybVar;
            return;
        }
        char d = il1Var.d();
        if (d == 0) {
            cxbVar.m(this);
            twbVar.s();
            twbVar.e.append((char) 65533);
            cxbVar.c = yybVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                cxbVar.l(this);
                twbVar.s();
                cxbVar.j();
                cxbVar.c = szb.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            twbVar.s();
            twbVar.e.append(d);
            cxbVar.c = yybVar;
        }
    }
}
