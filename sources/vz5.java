// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class vz5 extends ei0 implements Serializable {
    public final transient mp9 e;
    public final transient int f;

    public vz5(mp9 mp9Var, int i) {
        this.e = mp9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new a06(this);
    }

    @Override // r3
    public final Collection g() {
        return (pz5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new zz5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        uz5 uz5Var = (uz5) this.e.get(obj);
        if (uz5Var != null) {
            return uz5Var;
        }
        xu4 xu4Var = uz5.b;
        return hp9.e;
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
    public yz5 a() {
        return this.e;
    }
}
