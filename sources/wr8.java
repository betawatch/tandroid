// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wr8 implements hca {
    public final String a;
    public final vr8 b;

    public wr8(String str, vr8 vr8Var) {
        vr8Var.getClass();
        this.a = str;
        this.b = vr8Var;
    }

    @Override // hca
    public final String a() {
        return this.a;
    }

    @Override // hca
    public final boolean c() {
        return false;
    }

    @Override // hca
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hca
    public final z8i e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr8)) {
            return false;
        }
        wr8 wr8Var = (wr8) obj;
        return this.a.equals(wr8Var.a) && lv5.a(this.b, wr8Var.b);
    }

    @Override // hca
    public final int f() {
        return 0;
    }

    @Override // hca
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hca
    public final List getAnnotations() {
        return f44.a;
    }

    @Override // hca
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // hca
    public final hca i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hca
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
