// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class x96 implements lda {
    public final lda a;
    public final lda b;

    public x96(lda ldaVar, lda ldaVar2) {
        ldaVar.getClass();
        ldaVar2.getClass();
        this.a = ldaVar;
        this.b = ldaVar2;
    }

    @Override // lda
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // lda
    public final boolean c() {
        return false;
    }

    @Override // lda
    public final int d(String str) {
        str.getClass();
        Integer b = nib.b(str);
        if (b != null) {
            return b.intValue();
        }
        ue6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // lda
    public final j4f e() {
        return wib.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x96)) {
            return false;
        }
        x96 x96Var = (x96) obj;
        return vu5.a(this.a, x96Var.a) && vu5.a(this.b, x96Var.b);
    }

    @Override // lda
    public final int f() {
        return 2;
    }

    @Override // lda
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // lda
    public final List getAnnotations() {
        return g44.a;
    }

    @Override // lda
    public final List h(int i) {
        if (i >= 0) {
            return g44.a;
        }
        vka.i(of4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // lda
    public final lda i(int i) {
        if (i < 0) {
            vka.i(of4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        qmb.g("Unreached");
        return null;
    }

    @Override // lda
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
