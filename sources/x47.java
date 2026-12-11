// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x47 extends j0c {
    public final j0c e;
    public final rt5 f;
    public final rt5 g;

    public x47(j0c j0cVar, rt5 rt5Var, rt5 rt5Var2) {
        this.e = j0cVar;
        this.f = rt5Var;
        this.g = rt5Var2;
    }

    @Override // j0c
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // j0c
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        j0c j0cVar = this.e;
        return (!z || (obj2 = ((ch9) this.g).n.get(obj)) == null) ? j0cVar.b(obj) : j0cVar.b(obj2);
    }

    @Override // j0c
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // j0c
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // j0c
    public final g0c f(int i, g0c g0cVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, g0cVar, z);
        if (z) {
            Object obj = g0cVar.a;
            rt5 rt5Var = this.g;
            if (obj != null && (str2 = (String) rt5Var.get(obj)) != null) {
                g0cVar.a = str2;
            }
            Object obj2 = g0cVar.b;
            if (obj2 != null && (str = (String) rt5Var.get(obj2)) != null) {
                g0cVar.b = str;
            }
        }
        return g0cVar;
    }

    @Override // j0c
    public final int h() {
        return this.e.h();
    }

    @Override // j0c
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // j0c
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // j0c
    public final i0c m(int i, i0c i0cVar, long j) {
        String str;
        this.e.m(i, i0cVar, j);
        Object obj = i0cVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            i0cVar.a = str;
        }
        return i0cVar;
    }

    @Override // j0c
    public final int o() {
        return this.e.o();
    }
}
