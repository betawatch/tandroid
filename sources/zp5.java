// default package

import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zp5 extends kq {
    public final ac9 E() {
        if (this.b == 0) {
            return ac9.r;
        }
        return new ac9(this.b, (Object[]) this.c);
    }

    public final void F(u4c u4cVar, String str) {
        super.x(u4cVar, str);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override // kq
    public final oq5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // kq
    public final kq x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // kq
    public final kq y(Set set) {
        super.y(set);
        return this;
    }
}
