// default package

import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xr5 extends wp {
    public final re9 E() {
        if (this.b == 0) {
            return re9.r;
        }
        return new re9(this.b, (Object[]) this.c);
    }

    public final void F(q7c q7cVar, String str) {
        super.x(q7cVar, str);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override // wp
    public final ms5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // wp
    public final wp x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // wp
    public final wp y(Set set) {
        super.y(set);
        return this;
    }
}
