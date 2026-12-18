// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vub implements zj3 {
    @Override // zj3
    public final void a(z2c z2cVar, z2c z2cVar2, int i) {
        uub uubVar = new uub();
        bv6 bv6Var = (bv6) z2cVar.f;
        while (bv6Var != null && bv6Var != z2cVar2) {
            bv6 bv6Var2 = (bv6) bv6Var.f;
            uubVar.b(bv6Var);
            bv6Var = bv6Var2;
        }
        uubVar.g();
        bv6 bv6Var3 = (bv6) z2cVar.f;
        uubVar.f = bv6Var3;
        if (bv6Var3 != null) {
            bv6Var3.e = uubVar;
        }
        uubVar.e = z2cVar;
        z2cVar.f = uubVar;
        bv6 bv6Var4 = (bv6) z2cVar.b;
        uubVar.b = bv6Var4;
        if (((bv6) uubVar.f) == null) {
            bv6Var4.d = uubVar;
        }
    }

    @Override // zj3
    public final char b() {
        return '~';
    }

    @Override // zj3
    public final int c() {
        return 2;
    }

    @Override // zj3
    public final int d(yj3 yj3Var, yj3 yj3Var2) {
        return (yj3Var.g < 2 || yj3Var2.g < 2) ? 0 : 2;
    }

    @Override // zj3
    public final char e() {
        return '~';
    }
}
