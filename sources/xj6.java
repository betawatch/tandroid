// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xj6 implements fqa {
    public final fqa a;
    public final fqa b;

    public xj6(fqa fqaVar, fqa fqaVar2) {
        fqaVar.getClass();
        fqaVar2.getClass();
        this.a = fqaVar;
        this.b = fqaVar2;
    }

    @Override // fqa
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // fqa
    public final boolean c() {
        return false;
    }

    @Override // fqa
    public final int d(String str) {
        str.getClass();
        Integer b = mwb.b(str);
        if (b != null) {
            return b.intValue();
        }
        to6.k(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // fqa
    public final xlf e() {
        return vwb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xj6)) {
            return false;
        }
        xj6 xj6Var = (xj6) obj;
        return n46.a(this.a, xj6Var.a) && n46.a(this.b, xj6Var.b);
    }

    @Override // fqa
    public final int f() {
        return 2;
    }

    @Override // fqa
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // fqa
    public final List getAnnotations() {
        return w94.a;
    }

    @Override // fqa
    public final List h(int i) {
        if (i >= 0) {
            return w94.a;
        }
        wfa.n(pl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // fqa
    public final fqa i(int i) {
        if (i < 0) {
            wfa.n(pl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        qac.g("Unreached");
        return null;
    }

    @Override // fqa
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
