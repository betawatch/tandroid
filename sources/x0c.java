// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
