// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w17 extends xvb {
    public final xvb e;
    public final iq5 f;
    public final iq5 g;

    public w17(xvb xvbVar, iq5 iq5Var, iq5 iq5Var2) {
        this.e = xvbVar;
        this.f = iq5Var;
        this.g = iq5Var2;
    }

    @Override // xvb
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // xvb
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        xvb xvbVar = this.e;
        return (!z || (obj2 = ((xc9) this.g).n.get(obj)) == null) ? xvbVar.b(obj) : xvbVar.b(obj2);
    }

    @Override // xvb
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // xvb
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // xvb
    public final uvb f(int i, uvb uvbVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, uvbVar, z);
        if (z) {
            Object obj = uvbVar.a;
            iq5 iq5Var = this.g;
            if (obj != null && (str2 = (String) iq5Var.get(obj)) != null) {
                uvbVar.a = str2;
            }
            Object obj2 = uvbVar.b;
            if (obj2 != null && (str = (String) iq5Var.get(obj2)) != null) {
                uvbVar.b = str;
            }
        }
        return uvbVar;
    }

    @Override // xvb
    public final int h() {
        return this.e.h();
    }

    @Override // xvb
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // xvb
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // xvb
    public final wvb m(int i, wvb wvbVar, long j) {
        String str;
        this.e.m(i, wvbVar, j);
        Object obj = wvbVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            wvbVar.a = str;
        }
        return wvbVar;
    }

    @Override // xvb
    public final int o() {
        return this.e.o();
    }
}
