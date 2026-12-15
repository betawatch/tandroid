// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class xu5 extends sh0 implements Serializable {
    public final transient ki9 e;
    public final transient int f;

    public xu5(ki9 ki9Var, int i) {
        this.e = ki9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new cv5(this);
    }

    @Override // r3
    public final Collection g() {
        return (qu5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new bv5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        wu5 wu5Var = (wu5) this.e.get(obj);
        if (wu5Var != null) {
            return wu5Var;
        }
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // r3
    public final Set j() {
        ki9 ki9Var = this.e;
        iv5 iv5Var = ki9Var.b;
        if (iv5Var != null) {
            return iv5Var;
        }
        ii9 d = ki9Var.d();
        ki9Var.b = d;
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
    public av5 a() {
        return this.e;
    }
}
