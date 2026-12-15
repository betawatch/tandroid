// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class w57 extends j2c {
    public final j2c e;
    public final pu5 f;
    public final pu5 g;

    public w57(j2c j2cVar, pu5 pu5Var, pu5 pu5Var2) {
        this.e = j2cVar;
        this.f = pu5Var;
        this.g = pu5Var2;
    }

    @Override // j2c
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // j2c
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        j2c j2cVar = this.e;
        return (!z || (obj2 = ((ii9) this.g).n.get(obj)) == null) ? j2cVar.b(obj) : j2cVar.b(obj2);
    }

    @Override // j2c
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // j2c
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // j2c
    public final g2c f(int i, g2c g2cVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, g2cVar, z);
        if (z) {
            Object obj = g2cVar.a;
            pu5 pu5Var = this.g;
            if (obj != null && (str2 = (String) pu5Var.get(obj)) != null) {
                g2cVar.a = str2;
            }
            Object obj2 = g2cVar.b;
            if (obj2 != null && (str = (String) pu5Var.get(obj2)) != null) {
                g2cVar.b = str;
            }
        }
        return g2cVar;
    }

    @Override // j2c
    public final int h() {
        return this.e.h();
    }

    @Override // j2c
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // j2c
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // j2c
    public final i2c m(int i, i2c i2cVar, long j) {
        String str;
        this.e.m(i, i2cVar, j);
        Object obj = i2cVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            i2cVar.a = str;
        }
        return i2cVar;
    }

    @Override // j2c
    public final int o() {
        return this.e.o();
    }
}
