// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum zyb extends izb {
    public zyb() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        jwb jwbVar = swbVar.m;
        char d = kk1Var.d();
        if (d == 0) {
            swbVar.m(this);
            jwbVar.g.append((char) 65533);
            return;
        }
        if (d == '\"') {
            swbVar.c = izb.C0;
            return;
        }
        dxb dxbVar = izb.a;
        if (d == '>') {
            swbVar.m(this);
            swbVar.j();
            swbVar.c = dxbVar;
        } else {
            if (d != 65535) {
                jwbVar.g.append(d);
                return;
            }
            swbVar.l(this);
            swbVar.j();
            swbVar.c = dxbVar;
        }
    }
}
