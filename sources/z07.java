// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z07 extends dze {
    public final dze e;
    public final pp5 f;
    public final pp5 g;

    public z07(dze dzeVar, pp5 pp5Var, pp5 pp5Var2) {
        this.e = dzeVar;
        this.f = pp5Var;
        this.g = pp5Var2;
    }

    @Override // dze
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // dze
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        dze dzeVar = this.e;
        return (!z || (obj2 = ((ca9) this.g).n.get(obj)) == null) ? dzeVar.b(obj) : dzeVar.b(obj2);
    }

    @Override // dze
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // dze
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // dze
    public final aze f(int i, aze azeVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, azeVar, z);
        if (z) {
            Object obj = azeVar.a;
            pp5 pp5Var = this.g;
            if (obj != null && (str2 = (String) pp5Var.get(obj)) != null) {
                azeVar.a = str2;
            }
            Object obj2 = azeVar.b;
            if (obj2 != null && (str = (String) pp5Var.get(obj2)) != null) {
                azeVar.b = str;
            }
        }
        return azeVar;
    }

    @Override // dze
    public final int h() {
        return this.e.h();
    }

    @Override // dze
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // dze
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // dze
    public final cze m(int i, cze czeVar, long j) {
        String str;
        this.e.m(i, czeVar, j);
        Object obj = czeVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            czeVar.a = str;
        }
        return czeVar;
    }

    @Override // dze
    public final int o() {
        return this.e.o();
    }
}
