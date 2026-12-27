// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum xxd extends izd {
    public xxd() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        String g = hn1Var.g(izd.J0);
        int length = g.length();
        nwd nwdVar = swdVar.i;
        if (length > 0) {
            nwdVar.w(g);
        } else {
            nwdVar.j = true;
        }
        char d = hn1Var.d();
        if (d == 0) {
            swdVar.m(this);
            swdVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            swdVar.c = izd.h0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                swdVar.i.v(d);
                return;
            } else {
                swdVar.l(this);
                swdVar.c = izd.a;
                return;
            }
        }
        int[] c = swdVar.c('\"', true);
        nwd nwdVar2 = swdVar.i;
        if (c != null) {
            nwdVar2.x(c);
        } else {
            nwdVar2.v('&');
        }
    }
}
