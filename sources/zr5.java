// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class zr5 extends jr5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient ce9 b;
    public transient bs5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zr5)) {
            return false;
        }
        zr5 zr5Var = (zr5) obj;
        ie9 ie9Var = (ie9) this;
        if (ie9Var.size() != zr5Var.size() || o().size() != zr5Var.o().size()) {
            return false;
        }
        for (cv7 cv7Var : zr5Var.o()) {
            if (ie9Var.e.b(cv7Var.a) != cv7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // jr5
    public final pr5 h() {
        ce9 ce9Var = this.b;
        if (ce9Var != null) {
            return ce9Var;
        }
        pr5 h = super.h();
        this.b = (ce9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return n4f.c(o());
    }

    @Override // jr5
    public final int i(int i, Object[] objArr) {
        yec it = o().iterator();
        while (it.hasNext()) {
            cv7 cv7Var = (cv7) it.next();
            Arrays.fill(objArr, i, cv7Var.a() + i, cv7Var.a);
            i += cv7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final yec iterator() {
        return new wr5(o().iterator());
    }

    public final bs5 o() {
        bs5 bs5Var = this.c;
        if (bs5Var == null) {
            bs5Var = isEmpty() ? je9.s : new yr5(this, (byte) 0);
            this.c = bs5Var;
        }
        return bs5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
