// default package

import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
