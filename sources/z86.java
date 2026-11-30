// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class z86 implements hca {
    public final hca a;
    public final hca b;

    public z86(hca hcaVar, hca hcaVar2) {
        hcaVar.getClass();
        hcaVar2.getClass();
        this.a = hcaVar;
        this.b = hcaVar2;
    }

    @Override // hca
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // hca
    public final boolean c() {
        return false;
    }

    @Override // hca
    public final int d(String str) {
        str.getClass();
        Integer b = ihb.b(str);
        if (b != null) {
            return b.intValue();
        }
        wd6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // hca
    public final g3f e() {
        return rhb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z86)) {
            return false;
        }
        z86 z86Var = (z86) obj;
        return xt5.a(this.a, z86Var.a) && xt5.a(this.b, z86Var.b);
    }

    @Override // hca
    public final int f() {
        return 2;
    }

    @Override // hca
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // hca
    public final List getAnnotations() {
        return j34.a;
    }

    @Override // hca
    public final List h(int i) {
        if (i >= 0) {
            return j34.a;
        }
        qja.h(se4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // hca
    public final hca i(int i) {
        if (i < 0) {
            qja.h(se4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        llb.g("Unreached");
        return null;
    }

    @Override // hca
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
