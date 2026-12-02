// default package

import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class x96 implements mda {
    public final mda a;
    public final mda b;

    public x96(mda mdaVar, mda mdaVar2) {
        mdaVar.getClass();
        mdaVar2.getClass();
        this.a = mdaVar;
        this.b = mdaVar2;
    }

    @Override // mda
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // mda
    public final boolean c() {
        return false;
    }

    @Override // mda
    public final int d(String str) {
        str.getClass();
        Integer b = oib.b(str);
        if (b != null) {
            return b.intValue();
        }
        te6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // mda
    public final k4f e() {
        return xib.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x96)) {
            return false;
        }
        x96 x96Var = (x96) obj;
        return uu5.a(this.a, x96Var.a) && uu5.a(this.b, x96Var.b);
    }

    @Override // mda
    public final int f() {
        return 2;
    }

    @Override // mda
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // mda
    public final List getAnnotations() {
        return f44.a;
    }

    @Override // mda
    public final List h(int i) {
        if (i >= 0) {
            return f44.a;
        }
        wka.h(nf4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // mda
    public final mda i(int i) {
        if (i < 0) {
            wka.h(nf4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        rmb.g("Unreached");
        return null;
    }

    @Override // mda
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
