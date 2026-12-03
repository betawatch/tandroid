// default package

import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zr5 extends xp {
    public final se9 E() {
        if (this.b == 0) {
            return se9.r;
        }
        return new se9(this.b, (Object[]) this.c);
    }

    public final void F(r7c r7cVar, String str) {
        super.x(r7cVar, str);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override // xp
    public final os5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // xp
    public final xp x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // xp
    public final xp y(Set set) {
        super.y(set);
        return this;
    }
}
