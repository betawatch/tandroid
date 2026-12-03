// default package

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class vr8 implements bea {
    public final String a;
    public final ur8 b;

    public vr8(String str, ur8 ur8Var) {
        ur8Var.getClass();
        this.a = str;
        this.b = ur8Var;
    }

    @Override // bea
    public final String a() {
        return this.a;
    }

    @Override // bea
    public final boolean c() {
        return false;
    }

    @Override // bea
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // bea
    public final h5f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr8)) {
            return false;
        }
        vr8 vr8Var = (vr8) obj;
        return this.a.equals(vr8Var.a) && qv5.a(this.b, vr8Var.b);
    }

    @Override // bea
    public final int f() {
        return 0;
    }

    @Override // bea
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // bea
    public final List getAnnotations() {
        return b54.a;
    }

    @Override // bea
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // bea
    public final bea i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // bea
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
