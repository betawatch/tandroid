// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yvb implements cl3 {
    @Override // cl3
    public final void a(u3c u3cVar, u3c u3cVar2, int i) {
        xvb xvbVar = new xvb();
        iw6 iw6Var = (iw6) u3cVar.f;
        while (iw6Var != null && iw6Var != u3cVar2) {
            iw6 iw6Var2 = (iw6) iw6Var.f;
            xvbVar.b(iw6Var);
            iw6Var = iw6Var2;
        }
        xvbVar.g();
        iw6 iw6Var3 = (iw6) u3cVar.f;
        xvbVar.f = iw6Var3;
        if (iw6Var3 != null) {
            iw6Var3.e = xvbVar;
        }
        xvbVar.e = u3cVar;
        u3cVar.f = xvbVar;
        iw6 iw6Var4 = (iw6) u3cVar.b;
        xvbVar.b = iw6Var4;
        if (((iw6) xvbVar.f) == null) {
            iw6Var4.d = xvbVar;
        }
    }

    @Override // cl3
    public final char b() {
        return '~';
    }

    @Override // cl3
    public final int c() {
        return 2;
    }

    @Override // cl3
    public final int d(bl3 bl3Var, bl3 bl3Var2) {
        return (bl3Var.g < 2 || bl3Var2.g < 2) ? 0 : 2;
    }

    @Override // cl3
    public final char e() {
        return '~';
    }
}
