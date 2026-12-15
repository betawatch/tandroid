// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vp7 extends r3 {
    public final r3 e;
    public final xl4 f;

    public vp7(r3 r3Var, xl4 xl4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = xl4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new or6(this.e.a(), new ws6(this, (byte) 14));
    }

    @Override // r3
    public final Collection e() {
        return new q3(this, (byte) 0);
    }

    @Override // r3
    public final Set f() {
        return this.e.j();
    }

    @Override // r3
    public final Iterator h() {
        return new d16(this.e.g().iterator(), new lr6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return c4f.b((List) this.e.i(obj), new jr6(this.f, obj));
    }

    @Override // r3
    public final boolean k(Object obj, Object obj2) {
        return i(obj).remove(obj2);
    }

    @Override // r3
    public final int l() {
        return this.e.l();
    }
}
