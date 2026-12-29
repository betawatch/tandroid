// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vw8 implements oia {
    public final String a;
    public final uw8 b;

    public vw8(String str, uw8 uw8Var) {
        uw8Var.getClass();
        this.a = str;
        this.b = uw8Var;
    }

    @Override // oia
    public final String a() {
        return this.a;
    }

    @Override // oia
    public final boolean c() {
        return false;
    }

    @Override // oia
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // oia
    public final y0i e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw8)) {
            return false;
        }
        vw8 vw8Var = (vw8) obj;
        return this.a.equals(vw8Var.a) && vy5.a(this.b, vw8Var.b);
    }

    @Override // oia
    public final int f() {
        return 0;
    }

    @Override // oia
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // oia
    public final List getAnnotations() {
        return d64.a;
    }

    @Override // oia
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // oia
    public final oia i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // oia
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
