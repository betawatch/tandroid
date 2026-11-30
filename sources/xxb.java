// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum xxb extends izb {
    public xxb() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        String g = kk1Var.g(izb.G0);
        int length = g.length();
        nwb nwbVar = swbVar.i;
        if (length > 0) {
            nwbVar.w(g);
        } else {
            nwbVar.j = true;
        }
        char d = kk1Var.d();
        if (d == 0) {
            swbVar.m(this);
            swbVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            swbVar.c = izb.e0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                swbVar.i.v(d);
                return;
            } else {
                swbVar.l(this);
                swbVar.c = izb.a;
                return;
            }
        }
        int[] c = swbVar.c('\"', true);
        nwb nwbVar2 = swbVar.i;
        if (c != null) {
            nwbVar2.x(c);
        } else {
            nwbVar2.v('&');
        }
    }
}
