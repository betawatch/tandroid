// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class yp5 extends ip5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient rb9 b;
    public transient aq5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yp5)) {
            return false;
        }
        yp5 yp5Var = (yp5) obj;
        xb9 xb9Var = (xb9) this;
        if (xb9Var.size() != yp5Var.size() || o().size() != yp5Var.o().size()) {
            return false;
        }
        for (qs7 qs7Var : yp5Var.o()) {
            if (xb9Var.e.b(qs7Var.a) != qs7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // ip5
    public final op5 h() {
        rb9 rb9Var = this.b;
        if (rb9Var != null) {
            return rb9Var;
        }
        op5 h = super.h();
        this.b = (rb9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return o1f.c(o());
    }

    @Override // ip5
    public final int i(int i, Object[] objArr) {
        mcc it = o().iterator();
        while (it.hasNext()) {
            qs7 qs7Var = (qs7) it.next();
            Arrays.fill(objArr, i, qs7Var.a() + i, qs7Var.a);
            i += qs7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final mcc iterator() {
        return new vp5(o().iterator());
    }

    public final aq5 o() {
        aq5 aq5Var = this.c;
        if (aq5Var == null) {
            aq5Var = isEmpty() ? yb9.s : new xp5(this, (byte) 0);
            this.c = aq5Var;
        }
        return aq5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
