// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xfb implements yf3 {
    @Override // yf3
    public final void a(rnb rnbVar, rnb rnbVar2, int i) {
        wfb wfbVar = new wfb();
        yk6 yk6Var = (yk6) rnbVar.f;
        while (yk6Var != null && yk6Var != rnbVar2) {
            yk6 yk6Var2 = (yk6) yk6Var.f;
            wfbVar.b(yk6Var);
            yk6Var = yk6Var2;
        }
        wfbVar.g();
        yk6 yk6Var3 = (yk6) rnbVar.f;
        wfbVar.f = yk6Var3;
        if (yk6Var3 != null) {
            yk6Var3.e = wfbVar;
        }
        wfbVar.e = rnbVar;
        rnbVar.f = wfbVar;
        yk6 yk6Var4 = (yk6) rnbVar.b;
        wfbVar.b = yk6Var4;
        if (((yk6) wfbVar.f) == null) {
            yk6Var4.d = wfbVar;
        }
    }

    @Override // yf3
    public final char b() {
        return '~';
    }

    @Override // yf3
    public final int c() {
        return 2;
    }

    @Override // yf3
    public final int d(xf3 xf3Var, xf3 xf3Var2) {
        return (xf3Var.g < 2 || xf3Var2.g < 2) ? 0 : 2;
    }

    @Override // yf3
    public final char e() {
        return '~';
    }
}
