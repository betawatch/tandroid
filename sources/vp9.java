// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vp9 extends r06 {
    public final /* synthetic */ wp9 c;

    public vp9(wp9 wp9Var) {
        this.c = wp9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wp9 wp9Var = this.c;
        v2h.j(i, wp9Var.h);
        Object[] objArr = wp9Var.e;
        int i2 = i << 1;
        boolean z = wp9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // m06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
