// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zhb implements vf3 {
    @Override // vf3
    public final void a(tpb tpbVar, tpb tpbVar2, int i) {
        yhb yhbVar = new yhb();
        fm6 fm6Var = (fm6) tpbVar.f;
        while (fm6Var != null && fm6Var != tpbVar2) {
            fm6 fm6Var2 = (fm6) fm6Var.f;
            yhbVar.b(fm6Var);
            fm6Var = fm6Var2;
        }
        yhbVar.g();
        fm6 fm6Var3 = (fm6) tpbVar.f;
        yhbVar.f = fm6Var3;
        if (fm6Var3 != null) {
            fm6Var3.e = yhbVar;
        }
        yhbVar.e = tpbVar;
        tpbVar.f = yhbVar;
        fm6 fm6Var4 = (fm6) tpbVar.b;
        yhbVar.b = fm6Var4;
        if (((fm6) yhbVar.f) == null) {
            fm6Var4.d = yhbVar;
        }
    }

    @Override // vf3
    public final char b() {
        return '~';
    }

    @Override // vf3
    public final int c() {
        return 2;
    }

    @Override // vf3
    public final int d(uf3 uf3Var, uf3 uf3Var2) {
        return (uf3Var.g < 2 || uf3Var2.g < 2) ? 0 : 2;
    }

    @Override // vf3
    public final char e() {
        return '~';
    }
}
