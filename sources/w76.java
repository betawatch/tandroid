// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w76 implements bba {
    public final bba a;
    public final bba b;

    public w76(bba bbaVar, bba bbaVar2) {
        bbaVar.getClass();
        bbaVar2.getClass();
        this.a = bbaVar;
        this.b = bbaVar2;
    }

    @Override // bba
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // bba
    public final boolean c() {
        return false;
    }

    @Override // bba
    public final int d(String str) {
        str.getClass();
        Integer b = bgb.b(str);
        if (b != null) {
            return b.intValue();
        }
        kr5.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // bba
    public final m1f e() {
        return kgb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w76)) {
            return false;
        }
        w76 w76Var = (w76) obj;
        return us5.a(this.a, w76Var.a) && us5.a(this.b, w76Var.b);
    }

    @Override // bba
    public final int f() {
        return 2;
    }

    @Override // bba
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // bba
    public final List getAnnotations() {
        return g34.a;
    }

    @Override // bba
    public final List h(int i) {
        if (i >= 0) {
            return g34.a;
        }
        p0b.a(me4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // bba
    public final bba i(int i) {
        if (i < 0) {
            p0b.a(me4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        wtb.i("Unreached");
        return null;
    }

    @Override // bba
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
