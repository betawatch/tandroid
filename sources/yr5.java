// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class yr5 extends ir5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient de9 b;
    public transient as5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yr5)) {
            return false;
        }
        yr5 yr5Var = (yr5) obj;
        je9 je9Var = (je9) this;
        if (je9Var.size() != yr5Var.size() || o().size() != yr5Var.o().size()) {
            return false;
        }
        for (dv7 dv7Var : yr5Var.o()) {
            if (je9Var.e.b(dv7Var.a) != dv7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // ir5
    public final or5 h() {
        de9 de9Var = this.b;
        if (de9Var != null) {
            return de9Var;
        }
        or5 h = super.h();
        this.b = (de9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return o4f.c(o());
    }

    @Override // ir5
    public final int i(int i, Object[] objArr) {
        afc it = o().iterator();
        while (it.hasNext()) {
            dv7 dv7Var = (dv7) it.next();
            Arrays.fill(objArr, i, dv7Var.a() + i, dv7Var.a);
            i += dv7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final afc iterator() {
        return new vr5(o().iterator());
    }

    public final as5 o() {
        as5 as5Var = this.c;
        if (as5Var == null) {
            as5Var = isEmpty() ? ke9.s : new xr5(this, (byte) 0);
            this.c = as5Var;
        }
        return as5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
