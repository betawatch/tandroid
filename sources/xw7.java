// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xw7 extends r3 {
    public final r3 e;
    public final zo4 f;

    public xw7(r3 r3Var, zo4 zo4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = zo4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new ly6(this.e.a(), new cs6(this, (byte) 19));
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
        return new h76(this.e.g().iterator(), new iy6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return j0h.b((List) this.e.i(obj), new gy6(this.f, obj));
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
