// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class y06 extends ej0 implements Serializable {
    public final transient eq9 e;
    public final transient int f;

    public y06(eq9 eq9Var, int i) {
        this.e = eq9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new d16(this);
    }

    @Override // r3
    public final Collection g() {
        return (s06) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new c16(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        x06 x06Var = (x06) this.e.get(obj);
        if (x06Var != null) {
            return x06Var;
        }
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // r3
    public final Set j() {
        return this.e.keySet();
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
    public b16 a() {
        return this.e;
    }
}
