// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum zxd extends izd {
    public zxd() {
        super("Rcdata", 2);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char i = hn1Var.i();
        if (i == 0) {
            swdVar.m(this);
            hn1Var.a();
            swdVar.f((char) 65533);
        } else {
            if (i == '&') {
                swdVar.a(izd.d);
                return;
            }
            if (i == '<') {
                swdVar.a(izd.s);
            } else if (i != 65535) {
                swdVar.h(hn1Var.g('&', '<', 0));
            } else {
                swdVar.g(new kwd());
            }
        }
    }
}
