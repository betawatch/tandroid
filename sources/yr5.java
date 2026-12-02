// default package

import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yr5 extends wp {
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

    @Override // wp
    public final ns5 f() {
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
