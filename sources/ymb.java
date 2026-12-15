// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ymb implements kh3 {
    @Override // kh3
    public final void a(uub uubVar, uub uubVar2, int i) {
        xmb xmbVar = new xmb();
        rp6 rp6Var = (rp6) uubVar.f;
        while (rp6Var != null && rp6Var != uubVar2) {
            rp6 rp6Var2 = (rp6) rp6Var.f;
            xmbVar.b(rp6Var);
            rp6Var = rp6Var2;
        }
        xmbVar.g();
        rp6 rp6Var3 = (rp6) uubVar.f;
        xmbVar.f = rp6Var3;
        if (rp6Var3 != null) {
            rp6Var3.e = xmbVar;
        }
        xmbVar.e = uubVar;
        uubVar.f = xmbVar;
        rp6 rp6Var4 = (rp6) uubVar.b;
        xmbVar.b = rp6Var4;
        if (((rp6) xmbVar.f) == null) {
            rp6Var4.d = xmbVar;
        }
    }

    @Override // kh3
    public final char b() {
        return '~';
    }

    @Override // kh3
    public final int c() {
        return 2;
    }

    @Override // kh3
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        return (jh3Var.g < 2 || jh3Var2.g < 2) ? 0 : 2;
    }

    @Override // kh3
    public final char e() {
        return '~';
    }
}
