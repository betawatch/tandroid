// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class vv5 extends fv5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient gk9 b;
    public transient xv5 c;

    @Override // fv5
    public final lv5 c() {
        gk9 gk9Var = this.b;
        if (gk9Var != null) {
            return gk9Var;
        }
        lv5 c = super.c();
        this.b = (gk9) c;
        return c;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vv5)) {
            return false;
        }
        vv5 vv5Var = (vv5) obj;
        mk9 mk9Var = (mk9) this;
        if (mk9Var.size() != vv5Var.size() || o().size() != vv5Var.o().size()) {
            return false;
        }
        for (i08 i08Var : vv5Var.o()) {
            if (mk9Var.e.b(i08Var.a) != i08Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return kdf.c(o());
    }

    @Override // fv5
    public final int i(int i, Object[] objArr) {
        xmc it = o().iterator();
        while (it.hasNext()) {
            i08 i08Var = (i08) it.next();
            Arrays.fill(objArr, i, i08Var.a() + i, i08Var.a);
            i += i08Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final xmc iterator() {
        return new sv5(o().iterator());
    }

    public final xv5 o() {
        xv5 xv5Var = this.c;
        if (xv5Var == null) {
            xv5Var = isEmpty() ? nk9.s : new uv5(this, (byte) 0);
            this.c = xv5Var;
        }
        return xv5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
