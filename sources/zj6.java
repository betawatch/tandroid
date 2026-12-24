// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zj6 implements fra {
    public final fra a;
    public final fra b;

    public zj6(fra fraVar, fra fraVar2) {
        fraVar.getClass();
        fraVar2.getClass();
        this.a = fraVar;
        this.b = fraVar2;
    }

    @Override // fra
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // fra
    public final boolean c() {
        return false;
    }

    @Override // fra
    public final int d(String str) {
        str.getClass();
        Integer b = kxb.b(str);
        if (b != null) {
            return b.intValue();
        }
        wo6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // fra
    public final fnf e() {
        return txb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj6)) {
            return false;
        }
        zj6 zj6Var = (zj6) obj;
        return q46.a(this.a, zj6Var.a) && q46.a(this.b, zj6Var.b);
    }

    @Override // fra
    public final int f() {
        return 2;
    }

    @Override // fra
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // fra
    public final List getAnnotations() {
        return y94.a;
    }

    @Override // fra
    public final List h(int i) {
        if (i >= 0) {
            return y94.a;
        }
        vga.n(rl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // fra
    public final fra i(int i) {
        if (i < 0) {
            vga.n(rl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        w5c.h("Unreached");
        return null;
    }

    @Override // fra
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
