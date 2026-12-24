// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wwb implements el3 {
    @Override // el3
    public final void a(a5c a5cVar, a5c a5cVar2, int i) {
        vwb vwbVar = new vwb();
        lw6 lw6Var = (lw6) a5cVar.f;
        while (lw6Var != null && lw6Var != a5cVar2) {
            lw6 lw6Var2 = (lw6) lw6Var.f;
            vwbVar.b(lw6Var);
            lw6Var = lw6Var2;
        }
        vwbVar.g();
        lw6 lw6Var3 = (lw6) a5cVar.f;
        vwbVar.f = lw6Var3;
        if (lw6Var3 != null) {
            lw6Var3.e = vwbVar;
        }
        vwbVar.e = a5cVar;
        a5cVar.f = vwbVar;
        lw6 lw6Var4 = (lw6) a5cVar.b;
        vwbVar.b = lw6Var4;
        if (((lw6) vwbVar.f) == null) {
            lw6Var4.d = vwbVar;
        }
    }

    @Override // el3
    public final char b() {
        return '~';
    }

    @Override // el3
    public final int c() {
        return 2;
    }

    @Override // el3
    public final int d(dl3 dl3Var, dl3 dl3Var2) {
        return (dl3Var.g < 2 || dl3Var2.g < 2) ? 0 : 2;
    }

    @Override // el3
    public final char e() {
        return '~';
    }
}
