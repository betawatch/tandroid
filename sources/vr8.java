// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
    public final i5f e() {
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
        return this.a.equals(vr8Var.a) && pv5.a(this.b, vr8Var.b);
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
        return a54.a;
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
