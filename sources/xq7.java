// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xq7 extends r3 {
    public final r3 e;
    public final pr4 f;

    public xq7(r3 r3Var, pr4 pr4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = pr4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new qs6(this.e.a(), new rq6(this, (byte) 16));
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
        return new o16(this.e.g().iterator(), new ns6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return e7f.b((List) this.e.i(obj), new ls6(this.f, obj));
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
