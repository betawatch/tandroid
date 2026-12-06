// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class zs5 extends lh0 implements Serializable {
    public final transient ng9 e;
    public final transient int f;

    public zs5(ng9 ng9Var, int i) {
        this.e = ng9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new et5(this);
    }

    @Override // r3
    public final Collection g() {
        return (ss5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new dt5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        ys5 ys5Var = (ys5) this.e.get(obj);
        if (ys5Var != null) {
            return ys5Var;
        }
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // r3
    public final Set j() {
        ng9 ng9Var = this.e;
        kt5 kt5Var = ng9Var.b;
        if (kt5Var != null) {
            return kt5Var;
        }
        lg9 d = ng9Var.d();
        ng9Var.b = d;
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
    public ct5 a() {
        return this.e;
    }
}
