// default package

import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vu5 extends wq {
    public final fj9 D() {
        if (this.b == 0) {
            return fj9.r;
        }
        return new fj9(this.b, (Object[]) this.c);
    }

    public final void E(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override // wq
    public final jv5 e() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // wq
    public final wq x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // wq
    public final wq y(Set set) {
        super.y(set);
        return this;
    }
}
