// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum x0c extends x1c {
    public x0c() {
        super("CommentEndDash", 47);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        xyb xybVar = hzbVar.n;
        char d = wk1Var.d();
        w0c w0cVar = x1c.k0;
        if (d == 0) {
            hzbVar.m(this);
            StringBuilder sb = xybVar.e;
            sb.append('-');
            sb.append((char) 65533);
            hzbVar.c = w0cVar;
            return;
        }
        if (d == '-') {
            hzbVar.c = x1c.m0;
            return;
        }
        if (d == 65535) {
            hzbVar.l(this);
            hzbVar.i();
            hzbVar.c = x1c.a;
        } else {
            StringBuilder sb2 = xybVar.e;
            sb2.append('-');
            sb2.append(d);
            hzbVar.c = w0cVar;
        }
    }
}
