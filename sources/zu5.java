// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class zu5 extends sh0 implements Serializable {
    public final transient ni9 e;
    public final transient int f;

    public zu5(ni9 ni9Var, int i) {
        this.e = ni9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new ev5(this);
    }

    @Override // r3
    public final Collection g() {
        return (su5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new dv5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        yu5 yu5Var = (yu5) this.e.get(obj);
        if (yu5Var != null) {
            return yu5Var;
        }
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // r3
    public final Set j() {
        ni9 ni9Var = this.e;
        kv5 kv5Var = ni9Var.b;
        if (kv5Var != null) {
            return kv5Var;
        }
        li9 d = ni9Var.d();
        ni9Var.b = d;
        return d;
    }

    @Override // r3
    public final boolean k(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // r3
    public final int l() {
        return this.f;
    }

    @Override // r3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public cv5 a() {
        return this.e;
    }
}
